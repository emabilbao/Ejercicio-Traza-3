import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetalleArticuloManufacturado {
    private Long id;
    private int cantidad;
    private Articulo insumo;
}
