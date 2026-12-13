package modelo;

public abstract class Vehiculo {

	protected String placa;
	protected String marca;
	protected String modelo;
	protected int anio;
	protected double tarifaDiaria;
	protected boolean disponible;
	private String informacion;
	
	public Vehiculo(String placa, String marca, String modelo, int anio, double tarifaDiaria, boolean disponible) {
		this.placa = placa;
		this.marca = marca;
		this.modelo = modelo;
		this.anio = anio;
		this.tarifaDiaria = tarifaDiaria;
		this.disponible = disponible;
	}
	
	public abstract double calcularCostoBase(int dias);
	public abstract String getCategoria();
	
	@Override
	public String toString() {
	    return obtenerInformacion();
	}
	
	public String obtenerInformacion() {
		informacion = marca + " " + modelo + " " + anio + " con placas: " + placa;
		return informacion;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public int getAnio() {
		return anio;
	}

	public void setAnio(int anio) {
		this.anio = anio;
	}

	public double getTarifaDiaria() {
		return tarifaDiaria;
	}

	public void setTarifaDiaria(double tarifaDiaria) {
		this.tarifaDiaria = tarifaDiaria;
	}

	public boolean isDisponible() {
		return disponible;
	}

	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}

	public String getInformacion() {
		return informacion;
	}

	public void setInformacion(String informacion) {
		this.informacion = informacion;
	}
	
	
}
