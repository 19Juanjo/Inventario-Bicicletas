package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Bicicleta;

public class BicicletaRepository {

    // Insertar bicicleta
    public static void insertarBicicleta(Bicicleta bicicleta) {

        String sql = "INSERT INTO Bicicleta (nombre, modelo, tipo, precio, cantidad) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = Conexion.getConnection()) {

            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, bicicleta.getNombre());
            preparedStatement.setLong(2, bicicleta.getModelo());
            preparedStatement.setString(3, bicicleta.getTipo());
            preparedStatement.setDouble(4, bicicleta.getPrecio());
            preparedStatement.setLong(5, bicicleta.getCantidad());

            preparedStatement.execute();

            System.out.println("Se inserto correctamente la Bicicleta");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // Listar bicicleta
    public static List<Bicicleta> listarBicicleta() {
        List<Bicicleta> bicicletas = new ArrayList<>();
        String sql = "SELECT * FROM Bicicleta";

        try (Connection connection = Conexion.getConnection();
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(sql)) {

            // Recorremos el resultado y lo convertimos a objetos
            while (resultSet.next()) {
                bicicletas.add(new Bicicleta(
                        resultSet.getInt("id"),
                        resultSet.getString("nombre"),
                        resultSet.getInt("modelo"),
                        resultSet.getString("tipo"),
                        resultSet.getDouble("precio"),
                        resultSet.getLong("cantidad")));
            }

            if (bicicletas.isEmpty()) {
                System.out.println("No hay bicicletas registradas en el inventario.");
            } else {
                System.out.println("\n--- Inventario de Bicicletas ---");
                for (int i = 0; i < bicicletas.size(); i++) {
                    Bicicleta bicicleta = bicicletas.get(i); // Aquí accedes a cada bicicleta directamente
                    if (bicicleta.getCantidad() > 0) {
                        System.out.println(bicicleta.getNombre() + " ID: " + bicicleta.getId() + " Hay stock: " + bicicleta.getCantidad());
                    } else {
                        System.out.println(bicicleta.getNombre() + " ID: " + bicicleta.getId() + " No hay stock");
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bicicletas;
    }

    // buscar biclicleta especifica
    public static Bicicleta BuscarBicicleta(String nombreBuscar) {
        Bicicleta bicicleta = null;
        String sql = "SELECT * FROM Bicicleta WHERE nombre = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, nombreBuscar);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                bicicleta = new Bicicleta(
                        resultSet.getInt("id"),
                        resultSet.getString("nombre"),
                        resultSet.getInt("modelo"),
                        resultSet.getString("tipo"),
                        resultSet.getDouble("precio"),
                        resultSet.getLong("cantidad"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bicicleta;
    }

    // elimiar bicicleta
    public static void eliminarBicicleta(int id) {
        String sql = "DELETE FROM Bicicleta WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            int resultSet = preparedStatement.executeUpdate();

            if (resultSet > 0) {
                System.out.println("Bicicleta con Id: " + id + " eliminado.");
            } else {
                System.out.println("Bicicleta no encontrada.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Actualizar bicicleta
    public static void actualizarBicicleta(Integer id, String nuevoNombre, int nuevoModelo, String nuevoTipo, Double nuevoPrecio, Long nuevaCantidad) {
        String sql = "UPDATE Bicicleta SET nombre = ?, modelo = ?, tipo = ? , precio = ?, cantidad = ?  WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, nuevoNombre);
            preparedStatement.setLong(2, nuevoModelo);
            preparedStatement.setString(3, nuevoTipo);
            preparedStatement.setDouble(4, nuevoPrecio);
            preparedStatement.setDouble(5, nuevaCantidad);
            preparedStatement.setInt(6, id);

            int resultSet = preparedStatement.executeUpdate();

            if (resultSet > 0) {
                System.out.println("Bicicleta con ID: " + id + " actualizado.");
            } else {
                System.out.println("Bicicleta no encontrada.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //comprar bicicleta
    public static void comprarBicicleta(String nombre, int cantidadComprada) {
        String sql = "UPDATE Bicicleta SET cantidad = cantidad - ? WHERE nombre = ? AND cantidad >= ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setLong(1, cantidadComprada);
            preparedStatement.setString(2, nombre);
            preparedStatement.setInt(3, cantidadComprada);

            int resultSet = preparedStatement.executeUpdate();
            

            if (resultSet > 0) {
                System.out.println("Se compro correctamente la bicicleta y se desconto " + cantidadComprada + " cantidad de " + nombre);
            } else {
                System.out.println("No hay suficientes bicicletas a comprar, verifica en la opcion listar bicicletas cuantas hay disponibles:");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}