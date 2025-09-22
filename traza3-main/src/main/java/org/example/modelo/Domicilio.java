import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Domicilio {
    private Long id;
    private String calle;
    private int numero;
    private int cp;
    private int piso;
    private int nroDpto;
    private org.example.entidades.Localidad localidad;
}
