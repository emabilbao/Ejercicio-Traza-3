import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Provincia {
    private Long id;
    private String nombre;
    private org.example.entidades.Pais pais;
}
