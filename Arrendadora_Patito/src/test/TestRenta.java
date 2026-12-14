package test;

import control.ControladorRenta;
import gui.Interfaz;
import javax.swing.SwingUtilities;
import modelo.EmpresaRenta;

public class TestRenta {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EmpresaRenta modelo = new EmpresaRenta();
            Interfaz vista = new Interfaz();
            new ControladorRenta(modelo, vista);

            vista.setTitle("Sistema de Renta de Autos - MVC");
            vista.setSize(950, 600);
            vista.setLocationRelativeTo(null);
            vista.setDefaultCloseOperation(Interfaz.EXIT_ON_CLOSE);
            vista.setVisible(true);
        });
    }
}