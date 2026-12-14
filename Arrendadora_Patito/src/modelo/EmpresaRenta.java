package modelo;

import dao.ClienteDAO;
import dao.ConexionDB;
import dao.RentaDAO;
import dao.VehiculoDAO;
import java.time.LocalDate;
import java.util.ArrayList;

public class EmpresaRenta {

    private final ArrayList<Vehiculo> inventario;
    private final ArrayList<Cliente> clientes;
    private final ArrayList<Renta> historialRentas;

    private final ClienteDAO clienteDAO;
    private final VehiculoDAO vehiculoDAO;
    private final RentaDAO rentaDAO;

    public EmpresaRenta() {
        ConexionDB.inicializarTablas();

        this.clienteDAO = new ClienteDAO();
        this.vehiculoDAO = new VehiculoDAO();
        this.rentaDAO = new RentaDAO();

        this.clientes = clienteDAO.listarTodos();
        this.inventario = vehiculoDAO.listarTodos();
        this.historialRentas = rentaDAO.listarTodas(this.clientes, this.inventario);
    }

    public Vehiculo buscarVehiculoPorPlaca(String placa) {
        for (Vehiculo vehiculo : inventario) {
            if (vehiculo.getPlaca().equalsIgnoreCase(placa)) {
                return vehiculo;
            }
        }
        return null;
    }

    public boolean registrarVehiculo(Vehiculo vehiculo) {
        Vehiculo existente = buscarVehiculoPorPlaca(vehiculo.getPlaca());

        if (existente == null) {
            if (vehiculoDAO.insertar(vehiculo)) {
                inventario.add(vehiculo);
                return true;
            }
        }
        return false;
    }

    public boolean modificarVehiculo(String placa, String nuevaMarca, String nuevoModelo, int nuevoAnio, double nuevaTarifa) {
        Vehiculo vehiculo = buscarVehiculoPorPlaca(placa);

        if (vehiculo != null) {
            vehiculo.setMarca(nuevaMarca);
            vehiculo.setModelo(nuevoModelo);
            vehiculo.setAnio(nuevoAnio);
            vehiculo.setTarifaDiaria(nuevaTarifa);
            return vehiculoDAO.actualizar(vehiculo);
        }
        return false;
    }

    public boolean eliminarVehiculo(String placa) {
        Vehiculo vehiculo = buscarVehiculoPorPlaca(placa);

        if (vehiculo != null && vehiculo.isDisponible()) {
            if (vehiculoDAO.eliminar(vehiculo.getPlaca())) {
                inventario.remove(vehiculo);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Vehiculo> getInventario() {
        return inventario;
    }

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public ArrayList<Renta> getHistorialRentas() {
        return historialRentas;
    }

    public Cliente buscarClientePorId(String idCliente) {
        for (Cliente cliente : clientes) {
            if (cliente.getIdCliente().equalsIgnoreCase(idCliente)) {
                return cliente;
            }
        }
        return null;
    }

    public boolean registrarCliente(Cliente cliente) {
        if (buscarClientePorId(cliente.getIdCliente()) == null) {
            if (clienteDAO.insertar(cliente)) {
                clientes.add(cliente);
                return true;
            }
        }
        return false;
    }

    public boolean modificarCliente(String idCliente, String nuevoNombre, String nuevaLicencia, String nuevoTelefono, String nuevoCorreo) {
        Cliente cliente = buscarClientePorId(idCliente);

        if (cliente != null) {
            cliente.setNombre(nuevoNombre);
            cliente.setLicenciaConducir(nuevaLicencia);
            cliente.setTelefono(nuevoTelefono);
            cliente.setCorreo(nuevoCorreo);
            return clienteDAO.actualizar(cliente);
        }
        return false;
    }

    public boolean eliminarCliente(String idCliente) {
        Cliente cliente = buscarClientePorId(idCliente);

        if (cliente != null) {
            if (clienteDAO.eliminar(cliente.getIdCliente())) {
                clientes.remove(cliente);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Vehiculo> obtenerVehiculosDisponiblesPorCategoria(String categoria) {
        ArrayList<Vehiculo> disponibles = new ArrayList<>();

        for (Vehiculo vehiculo : inventario) {
            if (vehiculo.isDisponible() && vehiculo.getCategoria().equalsIgnoreCase(categoria)) {
                disponibles.add(vehiculo);
            }
        }
        return disponibles;
    }

    public Renta generarRenta(Cliente cliente, Vehiculo vehiculo, SeguroVehicular seguro, int dias) {
        if (vehiculo == null || !vehiculo.isDisponible() || dias <= 0) {
            return null;
        }

        if (buscarClientePorId(cliente.getIdCliente()) == null) {
            if (!registrarCliente(cliente)) {
                return null;
            }
        }

        String idRenta = "R-" + (historialRentas.size() + 1);
        Renta nuevaRenta = new Renta(idRenta, cliente, vehiculo, seguro, LocalDate.now(), dias);

        if (rentaDAO.insertar(nuevaRenta)) {
            vehiculo.setDisponible(false);
            vehiculoDAO.actualizar(vehiculo);
            historialRentas.add(nuevaRenta);
            return nuevaRenta;
        }
        return null;
    }

    public Renta buscarRentaPorId(String idRenta) {
        for (Renta renta : historialRentas) {
            if (renta.getIdRenta().equalsIgnoreCase(idRenta)) {
                return renta;
            }
        }
        return null;
    }

    public boolean modificarRenta(String idRenta, Vehiculo nuevoVehiculo, int nuevosDias, SeguroVehicular nuevoSeguro) {
        Renta renta = buscarRentaPorId(idRenta);

        if (renta != null && renta.getEstatus().equals("Activa")) {
            if (nuevoVehiculo != null && nuevoVehiculo != renta.getVehiculo()) {
                Vehiculo vehiculoAnterior = renta.getVehiculo();
                vehiculoAnterior.setDisponible(true);
                vehiculoDAO.actualizar(vehiculoAnterior);

                nuevoVehiculo.setDisponible(false);
                vehiculoDAO.actualizar(nuevoVehiculo);
                renta.setVehiculo(nuevoVehiculo);
            }

            renta.setDias(nuevosDias);
            renta.setSeguro(nuevoSeguro);
            renta.calcularTotal();
            return rentaDAO.actualizar(renta);
        }
        return false;
    }

    public boolean cancelarRenta(String idRenta) {
        Renta renta = buscarRentaPorId(idRenta);

        if (renta != null && renta.getEstatus().equals("Activa")) {
            renta.setEstatus("Cancelada");
            renta.getVehiculo().setDisponible(true);
            vehiculoDAO.actualizar(renta.getVehiculo());
            return rentaDAO.actualizar(renta);
        }
        return false;
    }

    public ArrayList<Renta> filtrarRentas(String periodo, String busquedaAuto) {
        ArrayList<Renta> resultado = new ArrayList<>();
        LocalDate hoy = LocalDate.now();

        for (Renta renta : historialRentas) {
            boolean cumplePeriodo = false;
            boolean cumpleAuto = false;

            if (periodo.equalsIgnoreCase("Todos")) {
                cumplePeriodo = true;
            } else if (periodo.equalsIgnoreCase("Día") || periodo.equalsIgnoreCase("Dia")) {
                cumplePeriodo = renta.getFechaRenta().equals(hoy);
            } else if (periodo.equalsIgnoreCase("Semana")) {
                LocalDate haceUnaSemana = hoy.minusDays(7);
                cumplePeriodo = !renta.getFechaRenta().isBefore(haceUnaSemana);
            } else if (periodo.equalsIgnoreCase("Mes")) {
                cumplePeriodo = renta.getFechaRenta().getMonth() == hoy.getMonth()
                             && renta.getFechaRenta().getYear() == hoy.getYear();
            }

            if (busquedaAuto == null || busquedaAuto.isEmpty()) {
                cumpleAuto = true;
            } else {
                String texto = busquedaAuto.toLowerCase();
                String placa = renta.getVehiculo().getPlaca().toLowerCase();
                String modelo = renta.getVehiculo().getModelo().toLowerCase();

                if (placa.contains(texto) || modelo.contains(texto)) {
                    cumpleAuto = true;
                }
            }

            if (cumplePeriodo && cumpleAuto) {
                resultado.add(renta);
            }
        }

        return resultado;
    }
    public String generarSiguienteIdCliente() {
        int max = 0;
        for (Cliente c : clientes) {
            String id = c.getIdCliente();
            if (id != null && id.startsWith("CLI-")) {
                try {
                 int num = Integer.parseInt(id.substring(4));
                 if (num > max) {
                     max = num;
                 }
              } catch (NumberFormatException ignored) {
            }
        }
    }
    return "CLI-" + (max + 1);
    }

    public Cliente buscarClientePorLicencia(String licencia) {
        for (Cliente c : clientes) {
          if (c.getLicenciaConducir().equalsIgnoreCase(licencia)) {
             return c;
          }
     }
     return null;
    }
    
}