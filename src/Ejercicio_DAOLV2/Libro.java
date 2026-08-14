package Ejercicio_DAOLV2;

import java.time.LocalDate;


public class Libro {
	
	private String titulo;
	private int paginas;
	private double precio;
	private LocalDate fecha;
	
	public Libro (String titulo, int paginas, double precio, LocalDate fecha) {
		this.titulo = titulo;
		this.paginas = paginas;
		this.precio = precio;
		this.fecha = fecha;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getPaginas() {
		return paginas;
	}

	public void setPaginas(int paginas) {
		this.paginas = paginas;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
	
	
	

}
