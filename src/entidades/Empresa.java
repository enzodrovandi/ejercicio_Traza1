package entidades;

import lombok.*;

import java.util.HashSet;
import java.util.Set;

@ToString(exclude = "sucursales")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Empresa {
    private Long id;
    private String nombre;
    private String razonSocial;
    private Long cuit;
    private String logo;

    private Set<Sucursal> sucursales = new HashSet<>();
}
