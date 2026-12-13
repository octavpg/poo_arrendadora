package modelo;
import java.time.LocalDate;

public class Renta {

	private String idRenta;
	private Cliente cliente;
	private Vehiculo vehiculo;
	private SeguroVehicular seguro;
	private LocalDate fechaRenta;
	private int dias;
	private double costoTotal;
	private String estatus;
	
	public Renta(String idRenta, Cliente cliente, Vehiculo vehiculo, SeguroVehicular seguro, LocalDate fechaRenta, int dias) {
		this.idRenta = idRenta;
		this.cliente = cliente;
		this.vehiculo = vehiculo;
		this.seguro = seguro;
		this.fechaRenta = fechaRenta;
		this.dias = dias;
		this.estatus = "Activa";
		
		this.costoTotal = calcularTotal();
	}
	
	public double calcularTotal() {
		this.costoTotal = vehiculo.calcularCostoBase(dias) +( seguro.calcularCosto()*dias);
		return costoTotal;
	}

	public String getIdRenta() {
		return idRenta;
	}

	public void setIdRenta(String idRenta) {
		this.idRenta = idRenta;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public Vehiculo getVehiculo() {
		return vehiculo;
	}

	public void setVehiculo(Vehiculo vehiculo) {
		this.vehiculo = vehiculo;
	}

	public SeguroVehicular getSeguro() {
		return seguro;
	}

	public void setSeguro(SeguroVehicular seguro) {
		this.seguro = seguro;
	}

	public LocalDate getFechaRenta() {
		return fechaRenta;
	}

	public void setFechaRenta(LocalDate fechaRenta) {
		this.fechaRenta = fechaRenta;
	}

	public int getDias() {
		return dias;
	}

	public void setDias(int dias) {
		this.dias = dias;
	}

	public double getCostoTotal() {
		return costoTotal;
	}

	public void setCostoTotal(double costoTotal) {
		this.costoTotal = costoTotal;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	
	
}
