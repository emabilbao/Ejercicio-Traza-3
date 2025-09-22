import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SucursalArticulo {
    private Long id;
    private Sucursal sucursal;
    private Articulo articulo;
    private int stock;
    private double precio;
}
