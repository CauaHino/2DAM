package main;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import dto.ComparacionViviendaDto;
import dto.PrecioMedioLocalidadDto;
import dto.RecuentoCaracteristicaDto;
import dto.RecuentoLocalidadDto;
import dto.ResumenPropietarioDto;
import modelos.Caracteristica;
import modelos.Proprietario;
import modelos.Vivienda;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class GestorInmobiliaria {

    public static void main(String[] args) {
        EntityManagerFactory emf = null;
        Scanner sc = new Scanner(System.in);

        try {
            emf = Persistence.createEntityManagerFactory("AccesoDatosPU");
            int opcion = -1;

            do {
                mostrarMenu();
                try {
                    opcion = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Introduce un número válido.");
                    continue;
                }

                switch (opcion) {
                    case 1: {
                        System.out.print("Introduce texto del nombre del propietario: ");
                        String texto = sc.nextLine();
                        mostrarResultados(consultarPropietariosPorNombre1(emf, texto));
                        break;
                    }
                    case 2: {
                        System.out.print("Introduce precio máximo: ");
                        BigDecimal precioMax = new BigDecimal(sc.nextLine());
                        System.out.print("Introduce superficie mínima: ");
                        BigDecimal supMin = new BigDecimal(sc.nextLine());
                        mostrarResultados(consultarViviendasDisponibles2(emf, precioMax, supMin));
                        break;
                    }
                    case 3: {
                        System.out.print("Introduce el NIF del propietario: ");
                        String nif = sc.nextLine();
                        mostrarResultados(consultarViviendasPorNifPropietario3(emf, nif));
                        break;
                    }
                    case 4: {
                        mostrarResultados(consultarViviendasSinFichaCatastral4(emf));
                        break;
                    }
                    case 5: {
                        mostrarResultados(consultarPropietariosSinViviendas5(emf));
                        break;
                    }
                    case 6: {
                        mostrarResultados(consultarViviendasConPrecioSuperiorAlValorCatastral6(emf));
                        break;
                    }
                    case 7: {
                        System.out.print("Introduce la localidad: ");
                        String localidad = sc.nextLine();
                        mostrarResultados(consultarTop5ViviendasMasBaratasPorMetroCuadrado7(emf, localidad));
                        break;
                    }
                    case 8: {
                        mostrarResultados(consultarPrecioMedioPorLocalidad8(emf));
                        break;
                    }
                    case 9: {
                        System.out.print("Introduce el mínimo de viviendas disponibles: ");
                        long minimo = Long.parseLong(sc.nextLine());
                        mostrarResultados(consultarLocalidadesConMinimoViviendasDisponibles9(emf, minimo));
                        break;
                    }
                    case 10: {
                        mostrarResultados(consultarResumenViviendasPorPropietario10(emf));
                        break;
                    }
                    case 11: {
                        mostrarResultados(consultarViviendasSinCaracteristicas11(emf));
                        break;
                    }
                    case 12: {
                        System.out.print("Introduce el ID de la vivienda: ");
                        Integer idVivienda = Integer.parseInt(sc.nextLine());
                        mostrarResultados(consultarCaracteristicasDeVivienda12(emf, idVivienda));
                        break;
                    }
                    case 13: {
                        System.out.print("Introduce la característica: ");
                        String caracteristica = sc.nextLine();
                        System.out.print("Introduce la localidad: ");
                        String localidad = sc.nextLine();
                        mostrarResultados(consultarViviendasPorCaracteristicaYLocalidad13(emf, caracteristica, localidad));
                        break;
                    }
                    case 14: {
                        mostrarResultados(consultarPropietariosConViviendasConPiscina14(emf));
                        break;
                    }
                    case 15: {
                        mostrarResultados(consultarNumeroViviendasPorCaracteristica15(emf));
                        break;
                    }
                    case 16: {
                        mostrarResultados(consultarViviendasConGarajeTerraza16(emf));
                        break;
                    }
                    case 0:
                        System.out.println("Saliendo de la aplicación...");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } while (opcion != 0);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            sc.close();
            if (emf != null && emf.isOpen()) {
                emf.close();
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n=== GESTOR INMOBILIARIA ===");
        System.out.println("1. Buscar propietarios por nombre");
        System.out.println("2. Buscar viviendas disponibles (precio máx y superficie mín)");
        System.out.println("3. Consultar viviendas de un propietario por NIF");
        System.out.println("4. Consultar viviendas sin ficha catastral");
        System.out.println("5. Consultar propietarios sin viviendas");
        System.out.println("6. Comparar precio y valor catastral (precio > valor catastral)");
        System.out.println("7. Top 5 viviendas más baratas por m² en una localidad");
        System.out.println("8. Consultar precio medio por localidad");
        System.out.println("9. Consultar localidades con un mínimo de viviendas disponibles");
        System.out.println("10. Consultar resumen de viviendas por propietario");
        System.out.println("11. Consultar viviendas sin características registradas");
        System.out.println("12. Consultar características de una vivienda");
        System.out.println("13. Buscar viviendas por característica y localidad");
        System.out.println("14. Consultar propietarios con viviendas que tengan piscina");
        System.out.println("15. Contar viviendas por característica");
        System.out.println("16. Consultar viviendas con garaje o terraza");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static <T> void mostrarResultados(List<T> lista) {
        if (lista == null || lista.isEmpty()) {
            System.out.println("No se encontraron coincidencias.");
        } else {
            for (T item : lista) {
                System.out.println(item);
            }
        }
    }

    // 1) Buscar propietarios por nombre
    public static List<Proprietario> consultarPropietariosPorNombre1(EntityManagerFactory emf, String texto) {
        EntityManager em = emf.createEntityManager();
        List<Proprietario> lista = new ArrayList<>();
        try {
            lista = em.createQuery(
                    "SELECT p FROM Proprietario p WHERE LOWER(p.nombre) LIKE :texto ORDER BY p.nombre ASC, p.id ASC",
                    Proprietario.class)
                    .setParameter("texto", "%" + texto.toLowerCase() + "%")
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return lista;
    }

    // 2) Buscar viviendas disponibles
    public static List<Vivienda> consultarViviendasDisponibles2(
            EntityManagerFactory emf, BigDecimal precioMaximo, BigDecimal superficieMinima) {
        EntityManager em = emf.createEntityManager();
        List<Vivienda> lista = new ArrayList<>();
        try {
            lista = em.createQuery(
                    "SELECT v FROM Vivienda v " +
                    "WHERE v.disponible = true " +
                    "AND v.precio IS NOT NULL " +
                    "AND v.precio <= :precioMax " +
                    "AND v.superficie >= :supMin " +
                    "ORDER BY v.precio ASC, v.id ASC",
                    Vivienda.class)
                    .setParameter("precioMax", precioMaximo)
                    .setParameter("supMin", superficieMinima)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return lista;
    }

    // 3) Consultar viviendas de un propietario por NIF
    public static List<Vivienda> consultarViviendasPorNifPropietario3(EntityManagerFactory emf, String nif) {
        EntityManager em = emf.createEntityManager();
        List<Vivienda> lista = new ArrayList<>();
        try {
            lista = em.createQuery(
                    "SELECT v FROM Vivienda v WHERE UPPER(v.proprietario.nif) = :nif ORDER BY v.localidad ASC, v.id ASC",
                    Vivienda.class)
                    .setParameter("nif", nif.toUpperCase())
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return lista;
    }

    // 4) Consultar viviendas sin ficha catastral
    public static List<Vivienda> consultarViviendasSinFichaCatastral4(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        List<Vivienda> lista = new ArrayList<>();
        try {
            lista = em.createQuery(
                    "SELECT v FROM Vivienda v WHERE v.fichaCatastral IS NULL ORDER BY v.localidad ASC, v.id ASC",
                    Vivienda.class)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return lista;
    }

    // 5) Consultar propietarios sin viviendas (usando IS EMPTY)
    public static List<Proprietario> consultarPropietariosSinViviendas5(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        List<Proprietario> lista = new ArrayList<>();
        try {
            lista = em.createQuery(
                    "SELECT p FROM Proprietario p WHERE p.viviendas IS EMPTY ORDER BY p.nombre ASC, p.id ASC",
                    Proprietario.class)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return lista;
    }

    // 6) Comparar precio y valor catastral
    public static List<ComparacionViviendaDto> consultarViviendasConPrecioSuperiorAlValorCatastral6(
            EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        List<ComparacionViviendaDto> lista = new ArrayList<>();
        try {
            lista = em.createQuery(
                    "SELECT new dto.ComparacionViviendaDto(v.id, v.localidad, v.precio, f.valorCatastral) " +
                    "FROM Vivienda v JOIN v.fichaCatastral f " +
                    "WHERE v.precio IS NOT NULL AND v.precio > f.valorCatastral " +
                    "ORDER BY v.precio DESC, v.id ASC",
                    ComparacionViviendaDto.class)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return lista;
    }

    // 7) Consultar las cinco viviendas más baratas por metro cuadrado
    public static List<Vivienda> consultarTop5ViviendasMasBaratasPorMetroCuadrado7(
            EntityManagerFactory emf, String localidad) {
        EntityManager em = emf.createEntityManager();
        List<Vivienda> lista = new ArrayList<>();
        try {
            lista = em.createQuery(
                    "SELECT v FROM Vivienda v " +
                    "WHERE LOWER(v.localidad) = :localidad " +
                    "AND v.disponible = true " +
                    "AND v.precio IS NOT NULL " +
                    "ORDER BY (v.precio / v.superficie) ASC, v.id ASC",
                    Vivienda.class)
                    .setParameter("localidad", localidad.toLowerCase())
                    .setMaxResults(5)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return lista;
    }

    // 8) Consultar el precio medio por localidad
    public static List<PrecioMedioLocalidadDto> consultarPrecioMedioPorLocalidad8(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        List<PrecioMedioLocalidadDto> lista = new ArrayList<>();
        try {
            lista = em.createQuery(
                    "SELECT new dto.PrecioMedioLocalidadDto(v.localidad, AVG(v.precio)) " +
                    "FROM Vivienda v " +
                    "WHERE v.disponible = true " +
                    "GROUP BY v.localidad " +
                    "ORDER BY v.localidad ASC",
                    PrecioMedioLocalidadDto.class)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return lista;
    }

    // 9) Consultar localidades con un mínimo de viviendas disponibles
    public static List<RecuentoLocalidadDto> consultarLocalidadesConMinimoViviendasDisponibles9(
            EntityManagerFactory emf, long minimo) {
        EntityManager em = emf.createEntityManager();
        List<RecuentoLocalidadDto> lista = new ArrayList<>();
        try {
            lista = em.createQuery(
                    "SELECT new dto.RecuentoLocalidadDto(v.localidad, COUNT(v)) " +
                    "FROM Vivienda v " +
                    "WHERE v.disponible = true " +
                    "GROUP BY v.localidad " +
                    "HAVING COUNT(v) >= :minimo " +
                    "ORDER BY COUNT(v) DESC, v.localidad ASC",
                    RecuentoLocalidadDto.class)
                    .setParameter("minimo", minimo)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return lista;
    }

    // 10) Consultar un resumen por propietario
    public static List<ResumenPropietarioDto> consultarResumenViviendasPorPropietario10(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        List<ResumenPropietarioDto> lista = new ArrayList<>();
        try {
            lista = em.createQuery(
                    "SELECT new dto.ResumenPropietarioDto(" +
                    "p.id, p.nombre, COUNT(v), COALESCE(SUM(v.superficie), 0)) " +
                    "FROM Proprietario p LEFT JOIN p.viviendas v " +
                    "GROUP BY p.id, p.nombre " +
                    "ORDER BY p.nombre ASC, p.id ASC",
                    ResumenPropietarioDto.class)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return lista;
    }

    // 11) Consultar viviendas sin características registradas
    public static List<Vivienda> consultarViviendasSinCaracteristicas11(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        List<Vivienda> lista = new ArrayList<>();
        try {
            lista = em.createQuery(
                    "SELECT v FROM Vivienda v WHERE v.caracteristicas IS EMPTY ORDER BY v.localidad ASC, v.id ASC",
                    Vivienda.class)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return lista;
    }

    // 12) Consultar las características de una vivienda
    public static List<Caracteristica> consultarCaracteristicasDeVivienda12(
            EntityManagerFactory emf, Integer viviendaId) {
        EntityManager em = emf.createEntityManager();
        List<Caracteristica> lista = new ArrayList<>();
        try {
            lista = em.createQuery(
                    "SELECT c FROM Vivienda v JOIN v.caracteristicas c WHERE v.id = :viviendaId ORDER BY c.nombre ASC",
                    Caracteristica.class)
                    .setParameter("viviendaId", viviendaId)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return lista;
    }

    // 13) Buscar viviendas por característica y localidad
    public static List<Vivienda> consultarViviendasPorCaracteristicaYLocalidad13(
            EntityManagerFactory emf, String caracteristica, String localidad) {
        EntityManager em = emf.createEntityManager();
        List<Vivienda> lista = new ArrayList<>();
        try {
            lista = em.createQuery(
                    "SELECT v FROM Vivienda v JOIN v.caracteristicas c " +
                    "WHERE v.disponible = true " +
                    "AND LOWER(c.nombre) = :caracteristica " +
                    "AND LOWER(v.localidad) = :localidad " +
                    "ORDER BY v.precio ASC NULLS LAST, v.id ASC",
                    Vivienda.class)
                    .setParameter("caracteristica", caracteristica.toLowerCase())
                    .setParameter("localidad", localidad.toLowerCase())
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return lista;
    }

    // 14) Consultar propietarios con viviendas que tengan piscina
    public static List<Proprietario> consultarPropietariosConViviendasConPiscina14(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        List<Proprietario> lista = new ArrayList<>();
        try {
            lista = em.createQuery(
                    "SELECT DISTINCT p FROM Proprietario p JOIN p.viviendas v JOIN v.caracteristicas c " +
                    "WHERE LOWER(c.nombre) = 'piscina' " +
                    "ORDER BY p.nombre ASC, p.id ASC",
                    Proprietario.class)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return lista;
    }

    // 15) Contar viviendas por característica
    public static List<RecuentoCaracteristicaDto> consultarNumeroViviendasPorCaracteristica15(
            EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        List<RecuentoCaracteristicaDto> lista = new ArrayList<>();
        try {
            lista = em.createQuery(
                    "SELECT new dto.RecuentoCaracteristicaDto(c.nombre, COUNT(v)) " +
                    "FROM Caracteristica c LEFT JOIN c.viviendas v " +
                    "GROUP BY c.id, c.nombre " +
                    "ORDER BY COUNT(v) DESC, c.nombre ASC",
                    RecuentoCaracteristicaDto.class)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return lista;
    }

    // 16) Consultar viviendas con garaje o terraza
    public static List<Vivienda> consultarViviendasConGarajeTerraza16(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        List<Vivienda> lista = new ArrayList<>();
        try {
            lista = em.createQuery(
                    "SELECT DISTINCT v FROM Vivienda v JOIN v.caracteristicas c " +
                    "WHERE LOWER(c.nombre) IN ('garaje', 'terraza') " +
                    "ORDER BY v.localidad ASC, v.id ASC",
                    Vivienda.class)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return lista;
    }
}