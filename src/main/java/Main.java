import java.util.Scanner;
import java.util.List;

import model.Bicicleta;
import repository.BicicletaRepository;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BicicletaRepository biciRepository = new BicicletaRepository();
        boolean salir = false;

        while (!salir) {
            System.out.println("\nMenú:");
            System.out.println("1. Agregar Bicicleta");
            System.out.println("2. Listar Bicicletas");
            System.out.println("3. Buscar bicicleta por ID");
            System.out.println("4. Buscar bicicleta por nombre");
            System.out.println("5. Actualizar bicicleta");
            System.out.println("6. Vender una bicicleta");
            System.out.println("7. Salir");
            System.out.print("Elija una opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();

            if (opcion == 1) {
                System.out.print("Ingrese nombre de la bici: ");
                String nombre = scanner.nextLine();

                System.out.print("Ingrese costo: ");
                Integer costo = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Ingrese cantidad: ");
                Integer cantidad = scanner.nextInt();
                scanner.nextLine();

                Bicicleta bicicleta = new Bicicleta(nombre, costo, cantidad);

                biciRepository.insertarBicicleta(bicicleta);

            } else if (opcion == 2) {
                System.out.println("Lista de Bicicletas:");
                List<Bicicleta> bicicletas = biciRepository.listarBicicletas();
                if (bicicletas.isEmpty()) {
                    System.out.println("No hay Bicicletas registrados");
                } else {
                    for (Bicicleta bici : bicicletas) {
                        System.out.println("Id: " + bici.getId() +
                                ", Nombre: " + bici.getNombre() +
                                ", Costo: " + bici.getCosto() +
                                ", Cantidad: " + bici.getCantidad());
                    }
                }

            } else if (opcion == 3) {
                System.out.print("Ingrese ID del bicicleta a consultar: ");
                Integer idConsultar = scanner.nextInt();
                scanner.nextLine();
                Bicicleta bicicletaConsultada = biciRepository.consultarBiciPorId(idConsultar);

                if (bicicletaConsultada != null) {
                    System.out.println("Bicicleta encontrado:");
                    System.out.println("Id: " + bicicletaConsultada.getId() +
                            ", Nombre: " + bicicletaConsultada.getNombre() +
                            ", Costo: " + bicicletaConsultada.getCosto() +
                            ", Cantidad: " + bicicletaConsultada.getCantidad());
                } else {
                    System.out.println("No se encontró bicicleta con ID: " + idConsultar);
                }

            } else if (opcion == 4) {
                System.out.print("Ingrese nombre a buscar: ");
                String nombreBuscar = scanner.nextLine();
                List<Bicicleta> bicicletasEncontradas = biciRepository.consultarBiciPorNombre(nombreBuscar);

                if (bicicletasEncontradas.isEmpty()) {
                    System.out.println("No se encontraron bicicletas con ese nombre");
                } else {
                    System.out.println("Bicicletas encontradas:");
                    for (Bicicleta bici : bicicletasEncontradas) {
                        System.out.println("Id: " + bici.getId() +
                                ", Nombre: " + bici.getNombre() +
                                ", Costo: " + bici.getCosto() +
                                ", Cantidad: " + bici.getCantidad());
                    }
                }

            } else if (opcion == 5) {
                System.out.print("Ingrese ID de la bicicleta a actualizar: ");
                Integer idActualizar = scanner.nextInt();
                scanner.nextLine();

                Bicicleta biciExistente = biciRepository.consultarBiciPorId(idActualizar);
                if (biciExistente != null) {
                    System.out.println("Bicicleta actual: Nombre: " + biciExistente.getNombre() +
                            ", Costo: " + biciExistente.getCosto() +
                            ", Cantidad: " + biciExistente.getCantidad());

                    System.out.print("Ingrese nuevo nombre (o Enter para mantener): ");
                    String nuevoNombre = scanner.nextLine();
                    if (nuevoNombre.isEmpty()) {
                        nuevoNombre = biciExistente.getNombre();
                    }

                    System.out.print("Ingrese nuevo costo (o Enter para mantener): ");
                    String costoInput = scanner.nextLine();
                    Integer nuevoCosto = biciExistente.getCosto();
                    if (!costoInput.isEmpty()) {
                        nuevoCosto = Integer.parseInt(costoInput);
                    }

                    System.out.print("Ingrese nueva cantidad (o Enter para mantener): ");
                    String cantidadInput = scanner.nextLine();
                    Integer nuevaCantidad = biciExistente.getCantidad();
                    if (!cantidadInput.isEmpty()) {
                        nuevaCantidad = Integer.parseInt(cantidadInput);
                    }

                    biciRepository.actualizarBici(idActualizar, nuevoNombre, nuevoCosto, nuevaCantidad);
                } else {
                    System.out.println("No se encontró bicicleta con ID: " + idActualizar);
                }
            } else if (opcion == 6) {
                System.out.print("Ingrese ID de la bicicleta a vender: ");
                Integer idVender = scanner.nextInt();
                scanner.nextLine();
                Bicicleta bici = biciRepository.consultarBiciPorId(idVender);
                if (bici == null) {
                    System.out.println("No se encontró bicicleta con ID: " + idVender);
                } else if (bici.getCantidad() <= 0) {
                    System.out.println("No hay stock disponible para esta bicicleta");
                } else {
                    biciRepository.actualizarBici(idVender, bici.getNombre(), bici.getCosto(), bici.getCantidad() - 1);
                    System.out.println("Bicicleta vendida correctamente");
                }

            } else if (opcion == 7) {
                salir = true;
                System.out.println("¡Hasta luego!");

            } else {
                System.out.println("Opción no válida");
            }
        }

        scanner.close();
    }
}