package modelo;

public class SUV extends Vehiculo {

	public SUV(String placa, String marca, String modelo, int anio, double tarifaDiaria, boolean disponible) {
		super(placa, marca, modelo, anio, tarifaDiaria, disponible);
	}

	@Override
	public double calcularCostoBase(int dias) {
		double tarifa = (tarifaDiaria*dias)*1.15;
		return tarifa;
	}

	@Override
	public String getCategoria() {
		return "SUV";
	}

}
