package Ejercicio;

/*Clase automóvil con los getters y setters*/

import java.sql.Date;

public class Automovil {
	private String matricula;
  	private Date fechaPermCirc;
    private String marca;
    private String modelo;

    public Automovil(String matricula, Date fechaPermCirc, String marca, String modelo) {
        this.matricula = matricula;
        this.fechaPermCirc = fechaPermCirc;
        this.marca = marca;
        this.modelo = modelo;
    }

	public String getMatricula() {
		return matricula;
	}

	public Date getFechaPermCirc() {
		return fechaPermCirc;
	}

	public String getMarca() {
		return marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public void setFechaPermCirc(Date fechaPermCirc) {
		this.fechaPermCirc = fechaPermCirc;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	
	 @Override
		public String toString() {
			return "Automovil [matricula=" + matricula + ", fechaPermCirc=" + fechaPermCirc + ", marca=" + marca
					+ ", modelo=" + modelo + "]";
		}
}
