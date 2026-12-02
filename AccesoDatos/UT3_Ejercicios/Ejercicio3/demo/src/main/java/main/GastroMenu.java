package main;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import dto.ResumenRestauranteDto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import modelos.Ingrediente;
import modelos.PasoReceta;
import modelos.Plato;
import modelos.Restaurante;

public class GastroMenu {

    public static void main(String[] args) {
        EntityManagerFactory emf = null;
        Scanner teclado = new Scanner(System.in);

        try {
            emf = Persistence.createEntityManagerFactory("ejercicio3");
            int opcion = -1;

            do {
                mostrarMenu();
                String entrada = teclado.nextLine().trim();
                try {
                    opcion = Integer.parseInt(entrada);
                } catch (NumberFormatException e) {
                    System.out.println("Introduce un número válido.");
                    continue;
                }

                if (opcion == 0) {
                    System.out.println("Saliendo de la aplicación...");
                    break;
                }

                EntityManager em = emf.createEntityManager();
                try {
                    switch (opcion) {
                        case 1:
                            crearReceta1(em, teclado);
                            break;
                        case 2:
                            actualizarPlato2(em, teclado);
                            break;
                        case 3:
                            consultarResumenPlatosDisponiblesPorRestaurante3(em, teclado);
                            break;
                        case 4:
                            borrarPasoYRenumerarReceta4(em, teclado);
                            break;
                        default:
                            System.out.println("Opción no válida.");
                    }
                } finally {
                    if (em.isOpen()) {
                        em.close();
                    }
                }
            } while (opcion != 0);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            teclado.close();
            if (emf != null && emf.isOpen()) {
                emf.close();
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n=== GESTOR GASTRONOMICO ===");
        System.out.println("1. Crear receta desde CSV");
        System.out.println("2. Actualizar plato");
        System.out.println("3. Consultar resumen de platos disponibles por restaurante");
        System.out.println("4. Borrar paso y renumerar receta");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    public static void crearReceta1(EntityManager em, Scanner teclado) {
        System.out.print("Nombre del nuevo plato: ");
        String nombrePlato = teclado.nextLine().trim();
        if (nombrePlato.isEmpty()) {
            System.out.println("El nombre del plato no puede estar vacío.");
            return;
        }

        System.out.print("Ruta del fichero CSV: ");
        String rutaCsv = teclado.nextLine().trim();
        if (rutaCsv.isEmpty()) {
            System.out.println("La ruta del CSV no puede estar vacía.");
            return;
        }

        List<Restaurante> restaurantes = em.createQuery(
                "SELECT r FROM Restaurante r ORDER BY r.nombre ASC",
                Restaurante.class)
                .getResultList();

        if (restaurantes.isEmpty()) {
            System.out.println("No hay restaurantes registrados.");
            return;
        }

        System.out.println("\nRestaurantes disponibles:");
        for (Restaurante r : restaurantes) {
            System.out.printf("ID: %d | Nombre: %s | Localidad: %s%n",
                    r.getId(), r.getNombre(), r.getLocalidad());
        }

        Integer idRestaurante = leerEntero(teclado, "Introduce el ID del restaurante: ");
        if (idRestaurante == null) {
            return;
        }

        Restaurante restaurante = em.find(Restaurante.class, idRestaurante);
        if (restaurante == null) {
            System.out.println("No existe ningún restaurante con ID " + idRestaurante + ".");
            return;
        }

        List<String[]> filasCsv;
        try {
            filasCsv = leerFilasCsv(Path.of(rutaCsv));
        } catch (IOException e) {
            System.out.println("Error al leer el archivo CSV: " + e.getMessage());
            return;
        } catch (IllegalArgumentException e) {
            System.out.println("Formato de CSV no válido: " + e.getMessage());
            return;
        }

        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();

            Plato plato = new Plato(nombrePlato, null, null, false, restaurante);
            restaurante.getPlatos().add(plato);

            for (String[] campos : filasCsv) {
                Integer numPaso = Integer.parseInt(campos[0].trim());
                String nombreIngrediente = campos[1].trim();
                String tiempoTexto = campos[2].trim();
                String descripcion = campos[3].trim();

                Ingrediente ingrediente = null;
                if (!nombreIngrediente.isEmpty()) {
                    ingrediente = em.find(Ingrediente.class, nombreIngrediente);
                    if (ingrediente == null) {
                        throw new IllegalArgumentException(
                                "El ingrediente '" + nombreIngrediente + "' no existe en la base de datos.");
                    }
                }

                Integer tiempoMinutos = tiempoTexto.isEmpty() ? null : Integer.parseInt(tiempoTexto);

                PasoReceta paso = new PasoReceta(numPaso, plato, ingrediente, descripcion, tiempoMinutos);
                plato.addPaso(paso);
            }

            em.persist(plato);
            tx.commit();
            System.out.println("Receta creada correctamente con ID de plato: " + plato.getId());
        } catch (Exception e) {
            rollbackSiActiva(tx);
            System.out.println("No se pudo crear la receta: " + e.getMessage());
        }
    }

    public static void actualizarPlato2(EntityManager em, Scanner teclado) {
        Integer idPlato = leerEntero(teclado, "Introduce el ID del plato: ");
        if (idPlato == null) {
            return;
        }

        Plato plato = em.find(Plato.class, idPlato);
        if (plato == null) {
            System.out.println("No existe ningún plato con ID " + idPlato + ".");
            return;
        }

        System.out.println("\nValores actuales del plato:");
        System.out.println("Nombre: " + plato.getNombre());
        System.out.println("Precio: " + plato.getPrecio());
        System.out.println("Disponible: " + plato.getDisponible());
        System.out.println("Calorías: " + plato.getCalorias());
        System.out.println("(Pulsa Enter vacío para conservar el valor actual)");

        System.out.print("Nuevo nombre [" + plato.getNombre() + "]: ");
        String nuevoNombre = teclado.nextLine().trim();

        System.out.print("Nuevo precio [" + plato.getPrecio() + "]: ");
        String nuevoPrecioStr = teclado.nextLine().trim();

        System.out.print("Nuevo disponible (true/false) [" + plato.getDisponible() + "]: ");
        String nuevoDisponibleStr = teclado.nextLine().trim();

        System.out.print("Nuevas calorías [" + plato.getCalorias() + "]: ");
        String nuevasCaloriasStr = teclado.nextLine().trim();

        BigDecimal nuevoPrecio = null;
        if (!nuevoPrecioStr.isEmpty()) {
            try {
                nuevoPrecio = new BigDecimal(nuevoPrecioStr);
            } catch (NumberFormatException e) {
                System.out.println("Precio no válido.");
                return;
            }
        }

        Boolean nuevoDisponible = null;
        if (!nuevoDisponibleStr.isEmpty()) {
            if ("true".equalsIgnoreCase(nuevoDisponibleStr) || "false".equalsIgnoreCase(nuevoDisponibleStr)) {
                nuevoDisponible = Boolean.parseBoolean(nuevoDisponibleStr);
            } else {
                System.out.println("Valor de disponible no válido (usa true o false).");
                return;
            }
        }

        Integer nuevasCalorias = null;
        if (!nuevasCaloriasStr.isEmpty()) {
            try {
                nuevasCalorias = Integer.parseInt(nuevasCaloriasStr);
            } catch (NumberFormatException e) {
                System.out.println("Calorías no válidas.");
                return;
            }
        }

        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            if (!nuevoNombre.isEmpty()) {
                plato.setNombre(nuevoNombre);
            }
            if (nuevoPrecio != null) {
                plato.setPrecio(nuevoPrecio);
            }
            if (nuevoDisponible != null) {
                plato.setDisponible(nuevoDisponible);
            }
            if (nuevasCalorias != null) {
                plato.setCalorias(nuevasCalorias);
            }
            tx.commit();
            System.out.println("Plato actualizado correctamente.");
        } catch (Exception e) {
            rollbackSiActiva(tx);
            System.out.println("Error al actualizar el plato: " + e.getMessage());
        }
    }

    public static void consultarResumenPlatosDisponiblesPorRestaurante3(EntityManager em, Scanner teclado) {
        List<ResumenRestauranteDto> resumen = em.createQuery(
                "SELECT new dto.ResumenRestauranteDto(r.id, r.nombre, COUNT(p), AVG(p.precio)) " +
                "FROM Restaurante r JOIN r.platos p " +
                "WHERE p.disponible = true " +
                "GROUP BY r.id, r.nombre " +
                "ORDER BY COUNT(p) DESC, r.nombre ASC",
                ResumenRestauranteDto.class)
                .getResultList();

        if (resumen.isEmpty()) {
            System.out.println("No hay platos disponibles registrados en ningún restaurante.");
            return;
        }

        System.out.println("\nResumen de platos disponibles por restaurante:");
        for (ResumenRestauranteDto dto : resumen) {
            System.out.printf("ID: %d | Restaurante: %s | Platos disponibles: %d | Precio medio: %.2f%n",
                    dto.id(), dto.nombre(), dto.cantidadPlatos(), dto.precioMedio());
        }
    }

    public static void borrarPasoYRenumerarReceta4(EntityManager em, Scanner teclado) {
        Integer idPlato = leerEntero(teclado, "Introduce el ID del plato: ");
        if (idPlato == null) {
            return;
        }

        Plato plato = em.find(Plato.class, idPlato);
        if (plato == null) {
            System.out.println("No existe ningún plato con ID " + idPlato + ".");
            return;
        }

        List<PasoReceta> pasos = plato.getPasos();
        if (pasos.isEmpty()) {
            System.out.println("El plato no tiene pasos registrados.");
            return;
        }

        System.out.println("\nPasos actuales de '" + plato.getNombre() + "':");
        for (PasoReceta paso : pasos) {
            System.out.printf("Paso %d: %s%n", paso.getNumPaso(), paso.getDescripcion());
        }

        Integer numPasoBorrar = leerEntero(teclado, "Introduce el número de paso a borrar: ");
        if (numPasoBorrar == null) {
            return;
        }

        PasoReceta pasoAEliminar = null;
        for (PasoReceta paso : pasos) {
            if (numPasoBorrar.equals(paso.getNumPaso())) {
                pasoAEliminar = paso;
                break;
            }
        }

        if (pasoAEliminar == null) {
            System.out.println("No existe ningún paso con número " + numPasoBorrar + " en este plato.");
            return;
        }

        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();

            plato.removePaso(pasoAEliminar);
            em.remove(pasoAEliminar);
            em.flush();

            int nuevoNum = 1;
            for (PasoReceta paso : plato.getPasos()) {
                if (!Integer.valueOf(nuevoNum).equals(paso.getNumPaso())) {
                    paso.setNumPaso(nuevoNum);
                    em.flush();
                }
                nuevoNum++;
            }

            tx.commit();
            System.out.println("Paso borrado y receta renumerada correctamente.");
        } catch (Exception e) {
            rollbackSiActiva(tx);
            System.out.println("Error al borrar o renumerar la receta: " + e.getMessage());
        }
    }

    private static List<String[]> leerFilasCsv(Path ruta) throws IOException {
        List<String[]> filas = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(ruta)) {
            String linea;
            boolean cabeceraSaltada = false;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }
                if (!cabeceraSaltada) {
                    cabeceraSaltada = true;
                    continue;
                }
                String[] campos = linea.split(";", 4);
                if (campos.length < 4) {
                    throw new IllegalArgumentException("Línea incompleta: " + linea);
                }
                filas.add(campos);
            }
        }
        return filas;
    }

    private static Integer leerEntero(Scanner teclado, String mensaje) {
        System.out.print(mensaje);
        String entrada = teclado.nextLine().trim();
        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            System.out.println("Introduce un número entero válido.");
            return null;
        }
    }

    private static void rollbackSiActiva(EntityTransaction tx) {
        if (tx != null && tx.isActive()) {
            tx.rollback();
        }
    }
}
