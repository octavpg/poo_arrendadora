package modelo;

public class AutoCompacto extends Vehiculo{

	public AutoCompacto(String placa, String marca, String modelo, int anio, double tarifaDiaria, boolean disponible) {
		super(placa, marca, modelo, anio, tarifaDiaria, disponible);
	}

	@Override
	public double calcularCostoBase(int dias) {
		double tarifa = tarifaDiaria*dias;
		return tarifa;
	}

	@Override
	public String getCategoria() {
		return "Auto compacto";
	}

}
