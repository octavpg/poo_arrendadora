package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionDB {
    private static final String URL = "jdbc:sqlite:arrendadora.db";

    public static Connection conectar() throws SQLException {
        Connection conn = DriverManager.getConnection(URL);
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON;");
        }
        return conn;
    }

    public static void inicializarTablas() {
        String sqlClientes = """
            CREATE TABLE IF NOT EXISTS clientes (
                id_cliente TEXT PRIMARY KEY,
                nombre TEXT NOT NULL,
                licencia_conducir TEXT NOT NULL,
                telefono TEXT,
                correo TEXT
            );
            """;

        String sqlVehiculos = """
            CREATE TABLE IF NOT EXISTS vehiculos (
                placa TEXT PRIMARY KEY,
                marca TEXT NOT NULL,
                modelo TEXT NOT NULL,
                anio INTEGER NOT NULL,
                tarifa_diaria REAL NOT NULL,
                disponible INTEGER NOT NULL,
                categoria TEXT NOT NULL
            );
            """;

        String sqlRentas = """
            CREATE TABLE IF NOT EXISTS rentas (
                id_renta TEXT PRIMARY KEY,
                id_cliente TEXT NOT NULL,
                placa_vehiculo TEXT NOT NULL,
                tipo_seguro TEXT NOT NULL,
                fecha_renta TEXT NOT NULL,
                dias INTEGER NOT NULL,
                costo_total REAL NOT NULL,
                estatus TEXT NOT NULL,
                FOREIGN KEY (id_cliente) REFERENCES clientes(id_cliente),
                FOREIGN KEY (placa_vehiculo) REFERENCES vehiculos(placa)
            );
            """;

        try (Connection conn = conectar();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sqlClientes);
            stmt.execute(sqlVehiculos);
            stmt.execute(sqlRentas);
        } catch (SQLException e) {
            System.err.println("Error al inicializar tablas: " + e.getMessage());
        }
    }
}