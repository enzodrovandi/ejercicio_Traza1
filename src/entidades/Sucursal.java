package entidades;

import lombok.*;

import java.time.LocalTime;

@ToString(exclude = "empresa")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Sucursal {
    private Long id;
    private String nombre;
    private LocalTime horarioApertura;
    private LocalTime horarioCierre;
    private boolean esCasaMatriz;

    private Empresa empresa;
    private Domicilio domicilio;
}
