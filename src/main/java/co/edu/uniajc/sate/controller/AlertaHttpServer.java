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
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;

public class AlertaHttpServer {
    private static final String RUTA = "/api/evaluaciones";

    public static void main(String[] args) throws IOException {
        Properties config = new Properties();
        try (var archivo = AlertaHttpServer.class
                .getResourceAsStream("/application.properties")) {
            if (archivo == null) {
                throw new IOException("Falta application.properties");
            }
            config.load(archivo);
        }

        int puerto = Integer.parseInt(config.getProperty("server.port", "8080"));
        EstudianteRepository repositorio = new EstudianteRepositoryEnMemoria();
        repositorio.guardar(new Estudiante(1L, "S001", "Ana", 3.2));

        EstudianteController controlador =
                new EstudianteController(repositorio, new GestorAlertas());

        HttpServer servidor = HttpServer.create(
                new InetSocketAddress("127.0.0.1", puerto), 0);
        servidor.createContext(RUTA, solicitud -> atender(solicitud, controlador));
        servidor.start();

        System.out.println(config.getProperty("app.name", "SATE-UNIAJC")
                + " disponible en http://127.0.0.1:" + puerto + RUTA);
    }

    private static void atender(HttpExchange solicitud, EstudianteController controlador)
            throws IOException {
        try {
            if (!RUTA.equals(solicitud.getRequestURI().getPath())) {
                responder(solicitud, 404, "{\"error\":\"Ruta no encontrada\"}");
                return;
            }
            if (!"POST".equals(solicitud.getRequestMethod())) {
                solicitud.getResponseHeaders().set("Allow", "POST");
                responder(solicitud, 405, "{\"error\":\"Utiliza el método POST\"}");
                return;
            }

            Map<String, String> datos = leerParametros(
                    solicitud.getRequestURI().getRawQuery());

            long id = Long.parseLong(datos.get("idEstudiante"));
            int clases = Integer.parseInt(datos.get("totalClases"));
            int faltas = Integer.parseInt(datos.get("inasistencias"));

            String resultado = controlador.evaluarEstudiante(id, clases, faltas)
                    .map(AlertaHttpServer::convertirAJson)
                    .orElse("{\"alerta\":null}");

            responder(solicitud, 200, resultado);
        } catch (IllegalArgumentException e) {
            responder(solicitud, 400, "{\"error\":\"Revisa el ID y los datos de asistencia\"}");
        } catch (NoSuchElementException e) {
            responder(solicitud, 404, "{\"error\":\"Estudiante no encontrado\"}");
        } finally {
            solicitud.close();
        }
    }

    private static Map<String, String> leerParametros(String consulta) {
        Map<String, String> datos = new HashMap<>();
        if (consulta != null) {
            for (String parametro : consulta.split("&")) {
                String[] partes = parametro.split("=", 2);
                if (partes.length != 2 || datos.putIfAbsent(partes[0], partes[1]) != null) {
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
