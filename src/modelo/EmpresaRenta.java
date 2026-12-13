package modelo;

import java.util.ArrayList;
import java.time.LocalDate;

public class EmpresaRenta {

    private ArrayList<Vehiculo> inventario;
    private ArrayList<Cliente> clientes;
    private ArrayList<Renta> historialRentas;

    public EmpresaRenta() {
        this.inventario = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.historialRentas = new ArrayList<>();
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
            inventario.add(vehiculo);
            return true;
        } else {
            return false; 
        }
    }

    public boolean modificarVehiculo(String placa, String nuevaMarca, String nuevoModelo, int nuevoAnio, double nuevaTarifa) {
        Vehiculo vehiculo = buscarVehiculoPorPlaca(placa);

        if (vehiculo != null) {
            vehiculo.setMarca(nuevaMarca);
            vehiculo.setModelo(nuevoModelo);
            vehiculo.setAnio(nuevoAnio);
            vehiculo.setTarifaDiaria(nuevaTarifa);
            return true; 
        } else {
            return false; 
        }
    }

    public boolean eliminarVehiculo(String placa) {
        Vehiculo vehiculo = buscarVehiculoPorPlaca(placa);

        if (vehiculo != null && vehiculo.isDisponible()) {
            inventario.remove(vehiculo);
            return true;
        } else {
            return false;
        }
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
            clientes.add(cliente);
            return true;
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
            registrarCliente(cliente);
        }

        String idRenta = "R-" + (historialRentas.size() + 1);

        Renta nuevaRenta = new Renta(idRenta, cliente, vehiculo, seguro, LocalDate.now(), dias);

        vehiculo.setDisponible(false);
        historialRentas.add(nuevaRenta);

        return nuevaRenta;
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
                renta.getVehiculo().setDisponible(true);
                nuevoVehiculo.setDisponible(false);
                renta.setVehiculo(nuevoVehiculo);
            }

            renta.setDias(nuevosDias);
            renta.setSeguro(nuevoSeguro);
            renta.calcularTotal(); 
            return true;
        }
        return false;
    }

    public boolean cancelarRenta(String idRenta) {
        Renta renta = buscarRentaPorId(idRenta);

        if (renta != null && renta.getEstatus().equals("Activa")) {
            renta.setEstatus("Cancelada");
            renta.getVehiculo().setDisponible(true);
            return true;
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
}
