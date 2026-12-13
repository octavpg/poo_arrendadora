package modelo;

public class Cliente {

	private String idCliente;
	private String nombre;
	private String licenciaConducir;
	private String telefono;
	private String correo;
	
	public Cliente(String idCliente, String nombre, String licenciaConducir, String telefono, String correo) {
		this.idCliente = idCliente;
		this.nombre = nombre;
		this.licenciaConducir = licenciaConducir;
		this.telefono = telefono;
		this.correo = correo;
	}

	public String getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(String idCliente) {
		this.idCliente = idCliente;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getLicenciaConducir() {
		return licenciaConducir;
	}

	public void setLicenciaConducir(String licenciaConducir) {
		this.licenciaConducir = licenciaConducir;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}
	
	
	
}
