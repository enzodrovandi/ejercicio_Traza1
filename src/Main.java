import entidades.*;
import repositorios.InMemoryRepository;

import javax.swing.*;
import javax.swing.text.html.Option;
import java.time.LocalTime;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        InMemoryRepository<Empresa> empresaRepository = new InMemoryRepository<>();
        System.out.println(" -----------PROBAMOS EL SISTEMA ----------");

        Pais argentina = Pais.builder()
                .id(1l)
                .nombre("Argentina")
                .build();

        Provincia buenosAires = Provincia.builder()
                .id(1l)
                .nombre("Buenos Aires")
                .pais(argentina)
                .build();

        Localidad caba = Localidad.builder()
                .id(1l)
                .nombre("CABA")
                .provincia(buenosAires)
                .build();

        Domicilio domicilio1 = Domicilio.builder()
                .id(1l)
                .calle("Rodriguez")
                .numero(123)
                .cp(1000)
                .localidad(caba)
                .build();

        Localidad laPlata = Localidad.builder()
                .id(2l)
                .nombre("La Plata")
                .provincia(buenosAires)
                .build();

        Domicilio domicilio2 = Domicilio.builder()
                .id(2l)
                .calle("Av San Martin")
                .numero(432)
                .cp(1200)
                .localidad(laPlata)
                .build();

        Provincia cordoba = Provincia.builder()
                .id(2l)
                .nombre("Cordoba")
                .pais(argentina)
                .build();

        Localidad cordobaCapital = Localidad.builder()
                .id(3l)
                .nombre("Cordoba Capital")
                .provincia(cordoba)
                .build();

        Domicilio domicilio3 = Domicilio.builder()
                .id(3l)
                .calle("Mona Jimenez")
                .numero(4321)
                .cp(2000)
                .localidad(cordobaCapital)
                .build();

        Localidad villaCarlosPaz = Localidad.builder()
                .id(4l)
                .nombre("Villa Carlos Paz")
                .provincia(cordoba)
                .build();

        Domicilio domicilio4 = Domicilio.builder()
                .id(4l)
                .calle("Saenz")
                .numero(8765)
                .cp(2100)
                .localidad(villaCarlosPaz)
                .build();

        Sucursal sucursal1 = Sucursal.builder()
                .id(1l)
                .nombre("Sucursal 1")
                .esCasaMatriz(true)
                .domicilio(domicilio1)
                .build();

        Sucursal sucursal2 = Sucursal.builder()
                .id(2l)
                .nombre("Sucursal 2")
                .esCasaMatriz(false)
                .horarioApertura(LocalTime.of(9,0))
                .horarioCierre(LocalTime.of(19,0))
                .domicilio(domicilio2)
                .build();

        Sucursal sucursal3 = Sucursal.builder()
                .id(3l)
                .nombre("Sucursal 3")
                .esCasaMatriz(true)
                .horarioApertura(LocalTime.of(9,0))
                .horarioCierre(LocalTime.of(18,30))
                .domicilio(domicilio3)
                .build();

        Sucursal sucursal4 = Sucursal.builder()
                .id(4l)
                .nombre("Sucursal 4")
                .esCasaMatriz(false)
                .horarioApertura(LocalTime.of(8,0))
                .horarioApertura(LocalTime.of(18,0))
                .domicilio(domicilio4)
                .build();

        Empresa empresa1 = Empresa.builder()
                .nombre("Empresa 1")
                .cuit(20123412l)
                .logo("Logo 1")
                .razonSocial("SA")
                .sucursales(new HashSet<>(Set.of(sucursal1, sucursal2)))
                .build();

        Empresa empresa2 = Empresa.builder()
                .nombre("Empresa 2")
                .cuit(202312342l)
                .logo("Logo 2")
                .razonSocial("SA")
                .sucursales(new HashSet<>(Set.of(sucursal1, sucursal2)))
                .build();


        sucursal1.setEmpresa(empresa1);
        sucursal2.setEmpresa(empresa1);
        sucursal3.setEmpresa(empresa2);
        sucursal4.setEmpresa(empresa2);

        empresaRepository.save(empresa1);
        empresaRepository.save(empresa2);

        System.out.println("\nTodas las empresas: ");
        List<Empresa> todasLasEmpresas = empresaRepository.findAll();
        //System.out.println(todasLasEmpresas);
        todasLasEmpresas.forEach(System.out::println);

        System.out.println("\nBuscar empresa por id=1:  ");
        Optional<Empresa> empresaConId = empresaRepository.findById(1L);
        System.out.println(empresaConId);

        System.out.println("\nBuscar empresa por nombre=empresa1:  ");
        List<Empresa> empresaPorNombre = empresaRepository.genericFindByField("nombre", "Empresa 1");
        System.out.println(empresaPorNombre);

        System.out.println("\nActualizar datos de empresa con id=1:");
        Optional<Empresa> cambiarCuitEmpresa1 = empresaRepository.genericUpdate(1l,Empresa.builder()
                .nombre("Empresa 1 Actualizada")
                .logo("Logo empresa 1 Actualizda")
                .razonSocial("SA")
                .sucursales(empresa1.getSucursales())
                .cuit(3214321l).build());
        System.out.println(cambiarCuitEmpresa1);

        System.out.println("\nEliminar empresa con ID=2: ");
        Optional<Empresa> eliminarEmpresaId2 = empresaRepository.genericDelete(2l);

        // Mostrar todas las empresas restantes
        System.out.println("\nTodas las empresas después de la eliminación:");
        List<Empresa> empresasRestantes = empresaRepository.findAll();
        empresasRestantes.forEach(System.out::println);

        // Mostrar las sucursales de una empresa determinada
        System.out.println("\nMostrar las sucursales de una empresa determinada");
        Optional<Empresa> empresa = empresaRepository.findById(1L);
        if (empresa.isPresent()) {
            System.out.println("Sucursales de la empresa con ID:");
            Set<Sucursal> sucursales = empresa.get().getSucursales();
            sucursales.forEach(System.out::println);
        } else {
            System.out.println("Empresa con ID " + " no encontrada.");
        }

    }
}