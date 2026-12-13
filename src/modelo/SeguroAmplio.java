package modelo;

public class SeguroAmplio implements SeguroVehicular {

	@Override
	public double calcularCosto() {
		return 350.0;
	}

	@Override
	public String obtenerCobertura() {
		return "Amplio";
	}

}
