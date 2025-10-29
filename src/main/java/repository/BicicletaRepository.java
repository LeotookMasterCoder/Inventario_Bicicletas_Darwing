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
    public void insertarBicicleta(Bicicleta bicicleta) {
        String sql = "INSERT INTO bicicleta (nombre, costo, cantidad) VALUES (?, ?, ?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sql)) {

            preparedStatement.setString(1, bicicleta.getNombre());
            preparedStatement.setInt(2, bicicleta.getCosto());
            preparedStatement.setInt(3, bicicleta.getCantidad());

            preparedStatement.executeUpdate();

            System.out.println("Bicicleta insertado correctamente");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Bicicleta> listarBicicletas() {
        List<Bicicleta> bicicletas = new ArrayList<>();
        String sql = "SELECT * FROM bicicleta";

        try (Connection connection = Conexion.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                bicicletas.add(new Bicicleta(
                        resultSet.getInt("id"),
                        resultSet.getString("nombre"),
                        resultSet.getInt("costo"),
                        resultSet.getInt("cantidad")));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bicicletas;
    }

    public Bicicleta consultarBiciPorId(Integer id) {
        Bicicleta bicicleta = null;
        String sql = "SELECT id, nombre, costo, cantidad FROM bicicleta WHERE id = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sql)) {

            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    bicicleta = new Bicicleta(
                            resultSet.getInt("id"),
                            resultSet.getString("nombre"),
                            resultSet.getInt("costo"),
                            resultSet.getInt("cantidad"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bicicleta;
    }

    public List<Bicicleta> consultarBiciPorNombre(String nombre) {
        List<Bicicleta> bicicletas = new ArrayList<>();
        String sql = "SELECT id, nombre, costo, cantidad FROM bicicleta WHERE nombre = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sql)) {

            preparedStatement.setString(1, nombre);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    bicicletas.add(new Bicicleta(
                            resultSet.getInt("id"),
                            resultSet.getString("nombre"),
                            resultSet.getInt("costo"),
                            resultSet.getInt("cantidad")));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bicicletas;
    }

    public void actualizarBici(Integer id, String nombre, Integer costo, Integer cantidad) {
        String sql = "UPDATE bicicleta SET nombre = ?, costo = ?, cantidad = ? WHERE id = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sql)) {

            preparedStatement.setString(1, nombre);
            preparedStatement.setInt(2, costo);
            preparedStatement.setInt(3, cantidad);
            preparedStatement.setInt(4, id);

            int filas = preparedStatement.executeUpdate();

            if (filas > 0) {
                System.out.println("Bicicleta actualizado correctamente");
            } else {
                System.out.println("No se encontró bicicleta con ID: " + id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void eliminarBiciPorId(Integer id) {
        String sql = "DELETE FROM bicicleta WHERE id = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sql)) {

            preparedStatement.setInt(1, id);
            int filas = preparedStatement.executeUpdate();

            if (filas > 0) {
                System.out.println("Bicicleta eliminado correctamente");
            } else {
                System.out.println("No se encontró bicicleta con ID: " + id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}