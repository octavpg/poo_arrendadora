package control;

import gui.Interfaz;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Cliente;
import modelo.EmpresaRenta;
import modelo.Renta;
import modelo.SeguroAmplio;
import modelo.SeguroBasico;
import modelo.SeguroVehicular;
import modelo.Vehiculo;

public class ControladorRenta implements ActionListener {

    private final EmpresaRenta modelo;
    private final Interfaz vista;
    private boolean filtrarPorPlacaActivo = false;

    public ControladorRenta(EmpresaRenta modelo, Interfaz vista) {
        this.modelo = modelo;
        this.vista = vista;
        configurarVistaInicial();
        registrarEventos();
        refrescarTodo();
    }

    private void configurarVistaInicial() {
        vista.getComboBox_Categoria().setModel(new DefaultComboBoxModel<>(
            new String[] { "Auto compacto", "SUV", "Camioneta de Carga" }
        ));
        cargarVehiculosPorCategoria();
    }

    private void registrarEventos() {
        vista.getBtn_BuscarVehiculo().addActionListener(this);
        vista.getBtn_RegistrarVehículo().addActionListener(this);
        vista.getBtn_ModificarDatosVehículo().addActionListener(this);
        vista.getBtn_EliminarVehiculo().addActionListener(this);
        vista.getComboBox_Filtro().addActionListener(this);

        vista.getComboBox_Categoria().addActionListener(this);
        vista.getBtn_Buscar().addActionListener(this);
        vista.getBtn_GuardarCambios().addActionListener(this);
        vista.getBtn_CancelarReservacion().addActionListener(this);

        vista.getBtn_BuscarCliente().addActionListener(this);
        vista.getBtn_RegistrarCliente().addActionListener(this);
        vista.getBtn_ModificarDatosCliente().addActionListener(this);
        vista.getBtn_EliminarCliente().addActionListener(this);

        vista.getBtn_ImprimirReporte().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == vista.getComboBox_Categoria()) {
            cargarVehiculosPorCategoria();
        } else if (src == vista.getBtn_BuscarVehiculo()) {
            filtrarPorPlacaActivo = true;
            refrescarTablaVehiculos();
        } else if (src == vista.getComboBox_Filtro()) {
            filtrarPorPlacaActivo = false;
            vista.getTextField_Placa().setText("");
            refrescarTablaVehiculos();
        } else if (src == vista.getBtn_RegistrarVehículo()) {
            registrarVehiculo();
        } else if (src == vista.getBtn_ModificarDatosVehículo()) {
            modificarVehiculo();
        } else if (src == vista.getBtn_EliminarVehiculo()) {
            eliminarVehiculo();
        } else if (src == vista.getBtn_RegistrarCliente()) {
            registrarCliente();
        } else if (src == vista.getBtn_BuscarCliente()) {
            buscarCliente();
        } else if (src == vista.getBtn_ModificarDatosCliente()) {
            modificarCliente();
        } else if (src == vista.getBtn_EliminarCliente()) {
            eliminarCliente();
        } else if (src == vista.getBtn_Buscar()) {
            buscarReservacion();
        } else if (src == vista.getBtn_GuardarCambios()) {
            guardarReservacion();
        } else if (src == vista.getBtn_CancelarReservacion()) {
            cancelarReservacion();
        } else if (src == vista.getBtn_ImprimirReporte()) {
            refrescarReporte();
        }
    }

    private Vehiculo crearVehiculoDesdeFormulario(boolean disponible) throws NumberFormatException {
        String placa = vista.getTextField_Placa().getText().trim();
        String marca = vista.getTextField_Marca().getText().trim();
        String modeloAuto = vista.getTextField_Modelo().getText().trim();
        int anio = Integer.parseInt(vista.getTextField_Año().getText().trim());
        double tarifa = Double.parseDouble(vista.getTextField_Tarifa().getText().trim());

        if (placa.isEmpty() || marca.isEmpty() || modeloAuto.isEmpty()) {
            throw new IllegalArgumentException("Completa placa, marca y modelo.");
        }

        String[] opciones = { "Auto compacto", "SUV", "Camioneta de Carga" };
        String categoria = (String) JOptionPane.showInputDialog(
            vista,
            "Selecciona la categoría del vehículo:",
            "Categoría",
            JOptionPane.QUESTION_MESSAGE,
            null,
            opciones,
            opciones[0]
        );

        if (categoria == null) {
            throw new IllegalArgumentException("Registro cancelado.");
        }

        if ("SUV".equalsIgnoreCase(categoria)) {
            return new modelo.SUV(placa, marca, modeloAuto, anio, tarifa, disponible);
        } else if ("Camioneta de Carga".equalsIgnoreCase(categoria)) {
            return new modelo.CamionetaCarga(placa, marca, modeloAuto, anio, tarifa, disponible);
        } else {
            return new modelo.AutoCompacto(placa, marca, modeloAuto, anio, tarifa, disponible);
        }
    }

    private void registrarVehiculo() {
        try {
            Vehiculo nuevo = crearVehiculoDesdeFormulario(true);
            if (modelo.registrarVehiculo(nuevo)) {
                filtrarPorPlacaActivo = false;
                limpiarCamposVehiculo();
                JOptionPane.showMessageDialog(vista, "Vehículo registrado.");
                refrescarTodo();
            } else {
                JOptionPane.showMessageDialog(vista, "No se pudo registrar (¿placa duplicada?).");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Datos inválidos de vehículo: " + ex.getMessage());
        }
    }

    private void limpiarCamposVehiculo() {
        vista.getTextField_Placa().setText("");
        vista.getTextField_Marca().setText("");
        vista.getTextField_Modelo().setText("");
        vista.getTextField_Año().setText("");
        vista.getTextField_Tarifa().setText("");
    }

    private void limpiarCamposCliente() {
        vista.getTextField_IdCliente().setText("");
        vista.getTextField_NombreCliente().setText("");
        vista.getTextField_TelefonoCliente().setText("");
        vista.getTextField_CorreoCliente().setText("");
        vista.getTextField_LicenciaCliente().setText("");
    }

    private void limpiarCamposReservacion() {
        vista.getTextField_IdReserva().setText("");
        vista.getTextField_DiasRenta().setText("");
        vista.getTextField_Nombre().setText("");
        vista.getTextField_Telefono().setText("");
        vista.getTextField_Correo().setText("");
        vista.getTextField_Licencia().setText("");
    }

    private void modificarVehiculo() {
        try {
            String placa = vista.getTextField_Placa().getText().trim();
            String marca = vista.getTextField_Marca().getText().trim();
            String modeloAuto = vista.getTextField_Modelo().getText().trim();
            if (placa.isEmpty() || marca.isEmpty() || modeloAuto.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Completa placa, marca y modelo para modificar.");
                return;
            }
            int anio = Integer.parseInt(vista.getTextField_Año().getText().trim());
            double tarifa = Double.parseDouble(vista.getTextField_Tarifa().getText().trim());

            if (modelo.modificarVehiculo(placa, marca, modeloAuto, anio, tarifa)) {
                filtrarPorPlacaActivo = false;
                limpiarCamposVehiculo();
                JOptionPane.showMessageDialog(vista, "Vehículo actualizado.");
                refrescarTodo();
            } else {
                JOptionPane.showMessageDialog(vista, "No se encontró el vehículo.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Revisa año y tarifa: " + ex.getMessage());
        }
    }

    private void eliminarVehiculo() {
        String placa = vista.getTextField_Placa().getText().trim();
        if (modelo.eliminarVehiculo(placa)) {
            filtrarPorPlacaActivo = false;
            limpiarCamposVehiculo();
            JOptionPane.showMessageDialog(vista, "Vehículo eliminado.");
            refrescarTodo();
        } else {
            JOptionPane.showMessageDialog(vista, "No se pudo eliminar (verifica placa, disponibilidad o si tiene rentas registradas).");
        }
    }

   private void registrarCliente() {
    String nombre = vista.getTextField_NombreCliente().getText().trim();
    String telefono = vista.getTextField_TelefonoCliente().getText().trim();
    String correo = vista.getTextField_CorreoCliente().getText().trim();
    String licencia = vista.getTextField_LicenciaCliente().getText().trim();

    if (nombre.isEmpty() || licencia.isEmpty()) {
        JOptionPane.showMessageDialog(vista, "Completa al menos nombre y licencia del cliente.");
        return;
    }

    if (modelo.buscarClientePorLicencia(licencia) != null) {
        JOptionPane.showMessageDialog(vista, "Ya existe un cliente registrado con esa licencia.");
        return;
    }

    String id = modelo.generarSiguienteIdCliente();
    Cliente c = new Cliente(id, nombre, licencia, telefono, correo);
    if (modelo.registrarCliente(c)) {
        limpiarCamposCliente();
        JOptionPane.showMessageDialog(vista, "Cliente registrado con ID: " + id);
        refrescarTablaClientes();
    } else {
        JOptionPane.showMessageDialog(vista, "No se pudo registrar el cliente.");
    }
}

    private void buscarCliente() {
        String id = vista.getTextField_IdCliente().getText().trim();
        Cliente c = modelo.buscarClientePorId(id);
        if (c != null) {
            vista.getTextField_NombreCliente().setText(c.getNombre());
            vista.getTextField_TelefonoCliente().setText(c.getTelefono());
            vista.getTextField_CorreoCliente().setText(c.getCorreo());
            vista.getTextField_LicenciaCliente().setText(c.getLicenciaConducir());
        } else {
            JOptionPane.showMessageDialog(vista, "Cliente no encontrado.");
        }
    }

    private void modificarCliente() {
        String id = vista.getTextField_IdCliente().getText().trim();
        String nombre = vista.getTextField_NombreCliente().getText().trim();
        String telefono = vista.getTextField_TelefonoCliente().getText().trim();
        String correo = vista.getTextField_CorreoCliente().getText().trim();
        String licencia = vista.getTextField_LicenciaCliente().getText().trim();

        if (id.isEmpty() || nombre.isEmpty() || licencia.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Completa ID, nombre y licencia para modificar.");
            return;
        }

        if (modelo.modificarCliente(id, nombre, licencia, telefono, correo)) {
            limpiarCamposCliente();
            JOptionPane.showMessageDialog(vista, "Cliente actualizado.");
            refrescarTodo();
        } else {
            JOptionPane.showMessageDialog(vista, "No se encontró el cliente.");
        }
    }

    private void eliminarCliente() {
        String id = vista.getTextField_IdCliente().getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Ingresa el ID del cliente a eliminar.");
            return;
        }

        if (modelo.eliminarCliente(id)) {
            limpiarCamposCliente();
            JOptionPane.showMessageDialog(vista, "Cliente eliminado.");
            refrescarTodo();
        } else {
            JOptionPane.showMessageDialog(vista, "No se pudo eliminar (verifica el ID o si el cliente tiene rentas registradas).");
        }
    }

    private void buscarReservacion() {
        String idRenta = vista.getTextField_IdReserva().getText().trim();
        Renta r = modelo.buscarRentaPorId(idRenta);
        if (r != null) {
            vista.getTextField_DiasRenta().setText(String.valueOf(r.getDias()));
            vista.getTextField_Nombre().setText(r.getCliente().getNombre());
            vista.getTextField_Telefono().setText(r.getCliente().getTelefono());
            vista.getTextField_Correo().setText(r.getCliente().getCorreo());
            vista.getTextField_Licencia().setText(r.getCliente().getLicenciaConducir());
            boolean esAmplio = "Amplio".equalsIgnoreCase(r.getSeguro().obtenerCobertura());
            vista.getChckbx_Amplio().setSelected(esAmplio);
            vista.getChckbx_Basico().setSelected(!esAmplio);
        } else {
            JOptionPane.showMessageDialog(vista, "Reservación no encontrada.");
        }
    }

    private void guardarReservacion() {
        try {
            int dias = Integer.parseInt(vista.getTextField_DiasRenta().getText().trim());
            SeguroVehicular seguro = vista.getChckbx_Amplio().isSelected()
                ? new SeguroAmplio()
                : new SeguroBasico();

            String idExistente = vista.getTextField_IdReserva().getText().trim();
            Vehiculo seleccionado = (Vehiculo) vista.getComboBox_Vehiculo().getSelectedItem();

            if (!idExistente.isEmpty() && modelo.buscarRentaPorId(idExistente) != null) {
                if (modelo.modificarRenta(idExistente, seleccionado, dias, seguro)) {
                    limpiarCamposReservacion();
                    JOptionPane.showMessageDialog(vista, "Reservación actualizada.");
                    refrescarTodo();
                } else {
                    JOptionPane.showMessageDialog(vista, "No se pudo actualizar (verifica que la reservación esté activa).");
                }
            } else {
                String licencia = vista.getTextField_Licencia().getText().trim();
                String nombre = vista.getTextField_Nombre().getText().trim();
                String telefono = vista.getTextField_Telefono().getText().trim();
                String correo = vista.getTextField_Correo().getText().trim();

                if (nombre.isEmpty() || licencia.isEmpty()) {
                    JOptionPane.showMessageDialog(vista, "Completa al menos el nombre y la licencia del cliente.");
                    return;
                }

                Cliente cliente = modelo.buscarClientePorLicencia(licencia);
                if (cliente == null) {
                     String idCliente = modelo.generarSiguienteIdCliente();
                    cliente = new Cliente(idCliente, nombre, licencia, telefono, correo);
                }

                Renta creada = modelo.generarRenta(cliente, seleccionado, seguro, dias);
                if (creada != null) {
                    limpiarCamposReservacion();
                    JOptionPane.showMessageDialog(vista, "Renta creada: " + creada.getIdRenta());
                    refrescarTodo();
                } else {
                    JOptionPane.showMessageDialog(vista, "Verifica vehículo disponible y días > 0.");
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Error al guardar reservación: " + ex.getMessage());
        }
    }

    private void cancelarReservacion() {
        String idRenta = vista.getTextField_IdReserva().getText().trim();
        if (modelo.cancelarRenta(idRenta)) {
            limpiarCamposReservacion();
            JOptionPane.showMessageDialog(vista, "Reservación cancelada.");
            refrescarTodo();
        } else {
            JOptionPane.showMessageDialog(vista, "No se pudo cancelar la reservación.");
        }
    }

    private void cargarVehiculosPorCategoria() {
        String categoria = String.valueOf(vista.getComboBox_Categoria().getSelectedItem());
        ArrayList<Vehiculo> disponibles = modelo.obtenerVehiculosDisponiblesPorCategoria(categoria);
        vista.getComboBox_Vehiculo().setModel(
            new DefaultComboBoxModel<>(disponibles.toArray(new Vehiculo[0]))
        );
    }

    private void refrescarTodo() {
        refrescarTablaVehiculos();
        refrescarTablaClientes();
        cargarVehiculosPorCategoria();
        refrescarReporte();
    }

    private void refrescarTablaVehiculos() {
        DefaultTableModel model = (DefaultTableModel) vista.getTable().getModel();
        model.setRowCount(0);

        String filtro = String.valueOf(vista.getComboBox_Filtro().getSelectedItem());
        String placaBusqueda = filtrarPorPlacaActivo
            ? vista.getTextField_Placa().getText().trim().toLowerCase()
            : "";

        for (Vehiculo v : modelo.getInventario()) {
            boolean cumpleFiltro = "Todos".equalsIgnoreCase(filtro)
                || ("Disponible".equalsIgnoreCase(filtro) && v.isDisponible())
                || ("No disponible".equalsIgnoreCase(filtro) && !v.isDisponible());

            boolean cumplePlaca = placaBusqueda.isEmpty()
                || v.getPlaca().toLowerCase().contains(placaBusqueda);

            if (cumpleFiltro && cumplePlaca) {
                model.addRow(new Object[] {
                    v.getMarca(),
                    v.getModelo(),
                    v.getAnio(),
                    v.getPlaca(),
                    v.getTarifaDiaria(),
                    v.isDisponible() ? "Disponible" : "No disponible"
                });
            }
        }
    }

    private void refrescarTablaClientes() {
        DefaultTableModel model = (DefaultTableModel) vista.getTable_1().getModel();
        model.setRowCount(0);

        for (Cliente c : modelo.getClientes()) {
            model.addRow(new Object[] {
                c.getIdCliente(),
                c.getNombre(),
                c.getTelefono(),
                c.getCorreo(),
                c.getLicenciaConducir()
            });
        }
    }

    private void refrescarReporte() {
        DefaultTableModel model = (DefaultTableModel) vista.getTable_2().getModel();
        model.setRowCount(0);

        String periodo = String.valueOf(vista.getComboBox_FiltroFecha().getSelectedItem());
        String referencia = vista.getTextField_FechaDeReferencia().getText().trim();
        LocalDate fechaRef = referencia.isEmpty() ? LocalDate.now() : LocalDate.parse(referencia);

        ArrayList<Renta> filtradas = modelo.filtrarRentas(periodo, fechaRef);
        double ingresos = 0;
        int rentados = 0;

        for (Renta r : filtradas) {
            model.addRow(new Object[] {
                r.getIdRenta(),
                r.getCliente().getNombre(),
                r.getVehiculo().getModelo(),
                r.getVehiculo().getPlaca(),
                r.getDias(),
                r.getSeguro().obtenerCobertura(),
                r.getFechaRenta(),
                r.getCostoTotal(),
                r.getEstatus()
            });
            if (!"Cancelada".equalsIgnoreCase(r.getEstatus())) {
                ingresos += r.getCostoTotal();
                rentados++;
            }
        }

        vista.getTextField_TotalReservaciones().setText(String.valueOf(filtradas.size()));
        vista.getTextField_VehículosRentados().setText(String.valueOf(rentados));
        vista.getTextField_IngresosTotales().setText(String.format("%.2f", ingresos));
    }
}