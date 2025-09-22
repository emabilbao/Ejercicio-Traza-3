import java.time.LocalTime;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("---- TRAZA 3: EMPRESAS + ARTICULOS ----");

        // Crear País y Provincias
        org.example.entidades.Pais argentina = org.example.entidades.Pais.builder().id(1L).nombre("Argentina").build();
        Provincia buenosAires = Provincia.builder().id(1L).nombre("Buenos Aires").pais(argentina).build();
        Provincia cordoba = Provincia.builder().id(2L).nombre("Córdoba").pais(argentina).build();

        // Localidades y domicilios
        Localidad caba = Localidad.builder().id(1L).nombre("CABA").provincia(buenosAires).build();
        Domicilio domicilio1 = Domicilio.builder().id(1L).calle("Calle 1").numero(100).cp(1000).piso(1).nroDpto(1).localidad(caba).build();

        Localidad laPlata = Localidad.builder().id(2L).nombre("La Plata").provincia(buenosAires).build();
        Domicilio domicilio2 = Domicilio.builder().id(2L).calle("Calle 2").numero(200).cp(2000).piso(2).nroDpto(2).localidad(laPlata).build();

        Localidad cordobaCapital = Localidad.builder().id(3L).nombre("Córdoba Capital").provincia(cordoba).build();
        Domicilio domicilio3 = Domicilio.builder().id(3L).calle("Calle 3").numero(300).cp(3000).piso(3).nroDpto(3).localidad(cordobaCapital).build();

        // Crear sucursales
        Sucursal sucursal1 = Sucursal.builder().id(1L).nombre("Sucursal CABA").horarioApertura(LocalTime.of(9, 0)).horarioCierre(LocalTime.of(18, 0)).esCasaMatriz(true).domicilio(domicilio1).build();
        Sucursal sucursal2 = Sucursal.builder().id(2L).nombre("Sucursal La Plata").horarioApertura(LocalTime.of(9, 0)).horarioCierre(LocalTime.of(18, 0)).esCasaMatriz(false).domicilio(domicilio2).build();
        Sucursal sucursal3 = Sucursal.builder().id(3L).nombre("Sucursal Córdoba").horarioApertura(LocalTime.of(9, 0)).horarioCierre(LocalTime.of(18, 0)).esCasaMatriz(true).domicilio(domicilio3).build();

        // Empresas
        Empresa empresa1 = Empresa.builder().id(1L).nombre("Empresa 1").razonSocial("RS1").cuil(11111111111L).sucursales(new HashSet<>(Set.of(sucursal1, sucursal2))).build();
        Empresa empresa2 = Empresa.builder().id(2L).nombre("Empresa 2").razonSocial("RS2").cuil(22222222222L).sucursales(new HashSet<>(Set.of(sucursal3))).build();

        sucursal1.setEmpresa(empresa1);
        sucursal2.setEmpresa(empresa1);
        sucursal3.setEmpresa(empresa2);

        // Categorías y unidades
        Categoria pizzas = Categoria.builder().id(1L).nombre("Pizzas").build();
        Categoria lomos = Categoria.builder().id(2L).nombre("Lomos").build();
        Categoria insumos = Categoria.builder().id(3L).nombre("Insumos").build();

        UnidadMedida gramos = UnidadMedida.builder().id(1L).nombre("Gramos").build();

        // Artículos insumo
        Articulo sal = Articulo.builder().id(1L).nombre("Sal").categoria(insumos).unidadMedida(gramos).esParaElaborar(true).build();
        Articulo harina = Articulo.builder().id(2L).nombre("Harina").categoria(insumos).unidadMedida(gramos).esParaElaborar(true).build();

        // Artículo manufacturado Pizza Hawaina
        Imagen img1 = Imagen.builder().id(1L).url("hawaina1.jpg").build();
        DetalleArticuloManufacturado det1 = DetalleArticuloManufacturado.builder().id(1L).cantidad(1).insumo(sal).build();
        DetalleArticuloManufacturado det2 = DetalleArticuloManufacturado.builder().id(2L).cantidad(2).insumo(harina).build();

        ArticuloManufacturado pizzaHawaina = ArticuloManufacturado.builder()
                .id(3L)
                .nombre("Pizza Hawaina")
                .categoria(pizzas)
                .unidadMedida(gramos)
                .esParaElaborar(false)
                .imagenes(Set.of(img1))
                .detalles(Set.of(det1, det2))
                .build();

        // --- Relación Sucursal - Artículo ---
        SucursalArticulo sa1 = SucursalArticulo.builder().id(1L).sucursal(sucursal1).articulo(pizzaHawaina).stock(10).precio(5000).build();
        SucursalArticulo sa2 = SucursalArticulo.builder().id(2L).sucursal(sucursal2).articulo(sal).stock(100).precio(50).build();

        sucursal1.getArticulos().add(sa1);
        sucursal2.getArticulos().add(sa2);

        pizzaHawaina.getSucursales().add(sa1);
        sal.getSucursales().add(sa2);

        // --- Mostrar resultados ---
        System.out.println("Empresas:");
        System.out.println(empresa1);
        System.out.println(empresa2);

        System.out.println("\nArtículos en Sucursal 1:");
        sucursal1.getArticulos().forEach(System.out::println);

        System.out.println("\nArtículos en Sucursal 2:");
        sucursal2.getArticulos().forEach(System.out::println);
    }
}
