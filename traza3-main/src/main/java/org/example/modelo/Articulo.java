import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Articulo {
    private Long id;
    private String nombre;
    private Categoria categoria;
    private UnidadMedida unidadMedida;
    private boolean esParaElaborar; // true si es insumo

    @Builder.Default
    private Set<SucursalArticulo> sucursales = new HashSet<>();
}
