package dao;

import java.sql.*;
import java.util.ArrayList;
import modelo.AutoCompacto;
import modelo.CamionetaCarga;
import modelo.SUV;
import modelo.Vehiculo;

public class VehiculoDAO {

    public boolean insertar(Vehiculo v) {
        String sql = "INSERT INTO vehiculos (placa, marca, modelo, anio, tarifa_diaria, disponible, categoria) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, v.getPlaca());
            ps.setString(2, v.getMarca());
            ps.setString(3, v.getModelo());
            ps.setInt(4, v.getAnio());
            ps.setDouble(5, v.getTarifaDiaria());
            ps.setInt(6, v.isDisponible() ? 1 : 0);
            ps.setString(7, v.getCategoria());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al insertar vehículo: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Vehiculo v) {
        String sql = "UPDATE vehiculos SET marca = ?, modelo = ?, anio = ?, tarifa_diaria = ?, disponible = ? WHERE placa = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, v.getMarca());
            ps.setString(2, v.getModelo());
            ps.setInt(3, v.getAnio());
            ps.setDouble(4, v.getTarifaDiaria());
            ps.setInt(5, v.isDisponible() ? 1 : 0);
            ps.setString(6, v.getPlaca());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al actualizar vehículo: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(String placa) {
        String sql = "DELETE FROM vehiculos WHERE placa = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, placa);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al eliminar vehículo: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Vehiculo> listarTodos() {
        ArrayList<Vehiculo> lista = new ArrayList<>();
        String sql = "SELECT * FROM vehiculos";
        try (Connection conn = ConexionDB.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                String placa = rs.getString("placa");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                int anio = rs.getInt("anio");
                double tarifa = rs.getDouble("tarifa_diaria");
                boolean disponible = rs.getInt("disponible") == 1;
                String categoria = rs.getString("categoria");

                Vehiculo v;
                switch (categoria) {
                    case "Auto compacto":
                        v = new AutoCompacto(placa, marca, modelo, anio, tarifa, disponible);
                        break;
                    case "SUV":
                        v = new SUV(placa, marca, modelo, anio, tarifa, disponible);
                        break;
                    case "Camioneta de Carga":
                        v = new CamionetaCarga(placa, marca, modelo, anio, tarifa, disponible);
                        break;
                    default:
                        continue;
                }
                lista.add(v);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar vehículos: " + e.getMessage());
        }
        return lista;
    }
}