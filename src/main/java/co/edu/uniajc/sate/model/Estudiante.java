package co.edu.uniajc.sate.model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Estudiante {
    private final Long idEstudiante;
    private final String codigo;
    private final String nombre;
    private final double promedioInicial;
    private final Map<String, Double> notas = new HashMap<>();
    private final Map<LocalDate, RegistroAsistencia> asistencias = new HashMap<>();

    public Estudiante(Long idEstudiante, String codigo, String nombre,
                      double promedioAcumulado) {
        this.idEstudiante = idEstudiante;
        this.codigo = codigo;
        this.nombre = nombre;
        this.promedioInicial = promedioAcumulado;
    }

    public Long getIdEstudiante() {
        return idEstudiante;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPromedioAcumulado() {
        return notas.values().stream().mapToDouble(Double::doubleValue).average().orElse(promedioInicial);
    }

    public void registrarNota(String actividad, double nota) {
        if (actividad == null || actividad.isBlank() || !Double.isFinite(nota) || nota < 0 || nota > 5) {
            throw new IllegalArgumentException("Actividad o nota inválida");
        }
        notas.put(actividad.strip(), nota);
    }

    public void registrarAsistencia(LocalDate fecha, boolean presente) {
        asistencias.put(fecha, new RegistroAsistencia(fecha.toEpochDay(), this, fecha, presente));
    }

    public int totalClases() {
        return asistencias.size();
    }

    public int inasistencias() {
        return (int) asistencias.values().stream().filter(registro -> !registro.esPresente()).count();
    }
}
