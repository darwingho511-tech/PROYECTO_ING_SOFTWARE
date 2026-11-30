package co.edu.uniajc.sate.view;

import co.edu.uniajc.sate.model.Alerta;
import java.time.LocalDateTime;

public record AlertaResponse(
        Long idAlerta,
        Long idEstudiante,
        String tipoAlerta,
        LocalDateTime fechaGeneracion
) {
    public static AlertaResponse desde(Alerta alerta) {
        return new AlertaResponse(
                alerta.getIdAlerta(),
                alerta.getEstudiante().getIdEstudiante(),
                alerta.getTipoAlerta(),
                alerta.getFechaGeneracion()
        );
    }
}
