package modelo;

public class CamionetaCarga extends Vehiculo{

	public CamionetaCarga(String placa, String marca, String modelo, int anio, double tarifaDiaria, boolean disponible) {
		super(placa, marca, modelo, anio, tarifaDiaria, disponible);
	}

	@Override
	public double calcularCostoBase(int dias) {
		double tarifa = (tarifaDiaria*dias)*1.30;
		return tarifa;
	}

	@Override
	public String getCategoria() {
		return "Camioneta de Carga";
	}

}
