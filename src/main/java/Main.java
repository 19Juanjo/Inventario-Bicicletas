import java.util.Scanner;

import model.Bicicleta;
import repository.BicicletaRepository;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        do {
            // Mostrar menú
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Insertar bicicleta");
            System.out.println("2. listar bicicletas");
            System.out.println("3. Consultar bicicleta especifico");
            System.out.println("4. Eliminar bicicleta");
            System.out.println("5. Actualizar bicicleta");
            System.out.println("6. Comprar Bicicleta");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    // Insertar bicicleta
                    System.out.print("Ingrese nombre: ");
                    String nombre = scanner.nextLine();

                    System.out.print("Ingrese el modelo: ");
                    int modelo = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Tipo (montaña, ruta, BMX, etc.): ");
                    String tipo = scanner.nextLine();

                    System.out.print("Precio: ");
                    Double precio = scanner.nextDouble();

                    System.out.print("Cantidad: ");
                    Long cantidad = scanner.nextLong();

                    Bicicleta bicicleta = new Bicicleta(nombre, modelo, tipo, precio, cantidad);
                    BicicletaRepository.insertarBicicleta(bicicleta);
                    break;

                case 2:
                    // Listar  bicicleta
                    System.out.println("Lista de Bicicleta:");
                    for (Bicicleta b : BicicletaRepository.listarBicicleta()) {
                        System.out.println("Id: " + b.getId() +
                                ", Nombre: " + b.getNombre() +
                                ", Modelo: " + b.getModelo() +
                                ", tipo: " + b.getPrecio() +
                                ", Cantidad: " + b.getCantidad());
                    }
                    break;
                case 3:
                    // Consultar bicicleta especifico
                    System.out.println("Ingrese el nombre de la bicicleta que desea consultar:");
                    String nombreBuscar = scanner.nextLine();
                    Bicicleta bicicletaEncontrada = BicicletaRepository.BuscarBicicleta(nombreBuscar);

                    if(bicicletaEncontrada !=null) {
                        System.out.println("bicicleta encontrada: ");
                        System.out.println("Id: " + bicicletaEncontrada.getId() +
                                ", Nombre: " + bicicletaEncontrada.getNombre() +
                                ", Modelo: " + bicicletaEncontrada.getModelo() +
                                ", Tipo: " + bicicletaEncontrada.getTipo() +
                                ", Cantidad: " + bicicletaEncontrada.getCantidad());
                    } else {
                        System.out.println("bicicleta no encontrada.");
                    }
                    break;

                case 4:
                    // eliminar bicicleta
                    System.out.println("Ingrese el id de la bicicleta a eliminar: ");
                    int Id = scanner.nextInt();

                    BicicletaRepository.eliminarBicicleta(Id);
                    break;

                case 5:
                    // Actualizar bicicleta
                    System.out.println("Ingrese el ID de la bicicleta a actualizar:");
                    int idBici = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Ingrese el nuevo nombre: ");
                    String nuevoNombre = scanner.nextLine();

                    System.out.print("Ingrese el nuevo modelo: ");
                    int nuevoModelo = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Ingrese el nuevo Tipo de bicicleta: ");
                    String nuevoTipo = scanner.nextLine();

                    System.out.print("Ingrese el nuevo Precio: ");
                    Double nuevoPrecio = scanner.nextDouble();

                    System.out.print("Ingrese la nueva Cantidad: ");
                    Long nuevaCantidad = scanner.nextLong();

                    BicicletaRepository.actualizarBicicleta(idBici, nuevoNombre, nuevoModelo, nuevoTipo, nuevoPrecio, nuevaCantidad);
                    
                    break;

                case 6:
                    // comprar bicicleta
                    System.out.println("Ingrese el nombre de la bicicleta a comprar:");
                    String nombreCompra = scanner.nextLine();

                    System.out.println("Ingrese la cantidad que desea comprar:");
                    int cantidadComprada = scanner.nextInt();

                    BicicletaRepository.comprarBicicleta(nombreCompra, cantidadComprada);
                    break;
                case 7:
                    // salir
                    System.out.println("Saliendooo .....");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 7);
        scanner.close();

    }
}

