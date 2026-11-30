package co.edu.uniajc.sate.model;

public class Estudiante {
    private final Long idEstudiante;
    private final String codigo;
    private final String nombre;
    private final double promedioAcumulado;

    public Estudiante(Long idEstudiante, String codigo, String nombre,
                      double promedioAcumulado) {
        this.idEstudiante = idEstudiante;
        this.codigo = codigo;
        this.nombre = nombre;
        this.promedioAcumulado = promedioAcumulado;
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
        return promedioAcumulado;
    }
}
