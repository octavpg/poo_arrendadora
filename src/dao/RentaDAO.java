package dao;

import modelo.Cliente;
import modelo.Renta;
import modelo.SeguroAmplio;
import modelo.SeguroBasico;
import modelo.SeguroVehicular;
import modelo.Vehiculo;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class RentaDAO {

    public boolean insertar(Renta r) {
        String sql = "INSERT INTO rentas (id_renta, id_cliente, placa_vehiculo, tipo_seguro, fecha_renta, dias, costo_total, estatus) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, r.getIdRenta());
            ps.setString(2, r.getCliente().getIdCliente());
            ps.setString(3, r.getVehiculo().getPlaca());
            ps.setString(4, r.getSeguro().obtenerCobertura());
            ps.setString(5, r.getFechaRenta().toString());
            ps.setInt(6, r.getDias());
            ps.setDouble(7, r.getCostoTotal());
            ps.setString(8, r.getEstatus());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al insertar renta: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Renta r) {
        String sql = "UPDATE rentas SET placa_vehiculo = ?, tipo_seguro = ?, dias = ?, costo_total = ?, estatus = ? WHERE id_renta = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, r.getVehiculo().getPlaca());
            ps.setString(2, r.getSeguro().obtenerCobertura());
            ps.setInt(3, r.getDias());
            ps.setDouble(4, r.getCostoTotal());
            ps.setString(5, r.getEstatus());
            ps.setString(6, r.getIdRenta());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al actualizar renta: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Renta> listarTodas(ArrayList<Cliente> clientes, ArrayList<Vehiculo> inventario) {
        ArrayList<Renta> lista = new ArrayList<>();
        String sql = "SELECT * FROM rentas";
        try (Connection conn = ConexionDB.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                String idCliente = rs.getString("id_cliente");
                String placaVehiculo = rs.getString("placa_vehiculo");

                Cliente cliente = null;
                for (Cliente c : clientes) {
                    if (c.getIdCliente().equalsIgnoreCase(idCliente)) {
                        cliente = c;
                        break;
                    }
                }

                Vehiculo vehiculo = null;
                for (Vehiculo v : inventario) {
                    if (v.getPlaca().equalsIgnoreCase(placaVehiculo)) {
                        vehiculo = v;
                        break;
                    }
                }

                if (cliente != null && vehiculo != null) {
                    SeguroVehicular seguro = rs.getString("tipo_seguro").equalsIgnoreCase("Amplio")
                            ? new SeguroAmplio()
                            : new SeguroBasico();

                    Renta r = new Renta(
                        rs.getString("id_renta"),
                        cliente,
                        vehiculo,
                        seguro,
                        LocalDate.parse(rs.getString("fecha_renta")),
                        rs.getInt("dias")
                    );
                    r.setEstatus(rs.getString("estatus"));
                    r.setCostoTotal(rs.getDouble("costo_total"));
                    lista.add(r);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al listar rentas: " + e.getMessage());
        }
        return lista;
    }
}