package co.edu.uniajc.sate.controller;

import co.edu.uniajc.sate.model.Estudiante;
import co.edu.uniajc.sate.repository.EstudianteRepository;
import co.edu.uniajc.sate.repository.EstudianteRepositoryEnMemoria;
import co.edu.uniajc.sate.service.GestorAlertas;
import co.edu.uniajc.sate.view.AlertaResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Optional;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;

public class AlertaHttpServer {
    public static void main(String[] args) throws IOException {
        Properties config = configuracion();
        int puerto = Integer.parseInt(config.getProperty("server.port", "8080"));
        EstudianteRepository repositorio = new EstudianteRepositoryEnMemoria();
        repositorio.guardar(new Estudiante(1L, "S001", "Ana", 3.2));
        EstudianteController controlador = new EstudianteController(repositorio, new GestorAlertas());
        HttpServer servidor = HttpServer.create(new InetSocketAddress("127.0.0.1", puerto), 0);
        servidor.createContext("/api/", solicitud -> atender(solicitud, controlador));
        servidor.start();
        System.out.println(config.getProperty("app.name") + " en http://127.0.0.1:" + puerto);
    }

    private static Properties configuracion() throws IOException {
        Properties config = new Properties();
        try (var archivo = AlertaHttpServer.class.getResourceAsStream("/application.properties")) {
            if (archivo == null) throw new IOException("Falta application.properties");
            config.load(archivo);
        }
        return config;
    }

    private static void atender(HttpExchange solicitud, EstudianteController controlador) throws IOException {
        try {
            if (!"POST".equals(solicitud.getRequestMethod())) {
                solicitud.getResponseHeaders().set("Allow", "POST");
                responder(solicitud, 405, "{\"error\":\"Utiliza POST\"}");
                return;
            }
            ejecutar(solicitud, controlador);
        } catch (IllegalArgumentException | DateTimeParseException e) {
            responder(solicitud, 400, "{\"error\":\"Datos inválidos\"}");
        } catch (NoSuchElementException e) {
            responder(solicitud, 404, "{\"error\":\"Estudiante o ruta no encontrados\"}");
        } finally {
            solicitud.close();
        }
    }

    private static void ejecutar(HttpExchange solicitud, EstudianteController controlador) throws IOException {
        var uri = solicitud.getRequestURI();
        var datos = leerParametros(uri.getRawQuery());
        String ruta = uri.getPath();
        if (!java.util.Set.of("/api/notas", "/api/asistencias", "/api/evaluaciones").contains(ruta)) {
            throw new NoSuchElementException();
        }
        long id = Long.parseLong(requerido(datos, "idEstudiante"));
        Optional<AlertaResponse> alerta = switch (ruta) {
            case "/api/notas" -> controlador.registrarNota(id, requerido(datos, "actividad"),
                    Double.parseDouble(requerido(datos, "nota")));
            case "/api/asistencias" -> controlador.registrarAsistencia(id, LocalDate.parse(requerido(datos, "fecha")),
                    presente(requerido(datos, "presente")));
            default -> controlador.evaluarEstudiante(id, Integer.parseInt(requerido(datos, "totalClases")),
                    Integer.parseInt(requerido(datos, "inasistencias")));
        };
        responder(solicitud, 200, alerta.map(AlertaHttpServer::convertirAJson).orElse("{\"alerta\":null}"));
    }

    private static String requerido(Map<String, String> datos, String clave) {
        String valor = datos.get(clave);
        if (valor == null || valor.isBlank()) throw new IllegalArgumentException(clave);
        return valor;
    }

    private static boolean presente(String valor) {
        return switch (valor) {
            case "true" -> true;
            case "false" -> false;
            default -> throw new IllegalArgumentException("presente");
        };
    }

    private static Map<String, String> leerParametros(String consulta) {
        Map<String, String> datos = new HashMap<>();
        if (consulta != null) {
            for (String parametro : consulta.split("&")) {
                String[] partes = parametro.split("=", 2);
                if (partes.length != 2 || datos.putIfAbsent(partes[0], URLDecoder.decode(partes[1], StandardCharsets.UTF_8)) != null) {
                    throw new IllegalArgumentException("Parámetro inválido");
                }
            }
        }
        return datos;
    }

    private static String convertirAJson(AlertaResponse alerta) {
        return """
                {"alerta":{"idAlerta":%d,"idEstudiante":%d,"tipoAlerta":"%s","fechaGeneracion":"%s"}}
                """.formatted(alerta.idAlerta(), alerta.idEstudiante(),
                        alerta.tipoAlerta(), alerta.fechaGeneracion());
    }

    private static void responder(HttpExchange solicitud, int estado, String json)
            throws IOException {
        byte[] contenido = json.getBytes(StandardCharsets.UTF_8);
        solicitud.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        solicitud.sendResponseHeaders(estado, contenido.length);
        solicitud.getResponseBody().write(contenido);
    }
}
