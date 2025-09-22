import lombok.*;

import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Empresa {
    private Long id;
    private String nombre;
    private String razonSocial;
    private Long cuil;
    private Set<Sucursal> sucursales;
}
