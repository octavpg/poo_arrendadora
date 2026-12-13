package modelo;

public class SeguroBasico implements SeguroVehicular{

	
	@Override
	public double calcularCosto() {
		return 150.0;
	}

	@Override
	public String obtenerCobertura() {
		return "Básico";
	}

}
