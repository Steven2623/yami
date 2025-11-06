package org.cineticketapi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GeneroDto {

    public static Object builder() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private Long id;
    private String nombre;
    private String descripcion;

    public String getId() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
