package Ejercicio_DAOLV2;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayList;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.lang.NumberFormatException;


public class LibroDAO {
	private Path ruta_archivo = Paths.get("Libreria.txt");
	
	public boolean guardarArchivo(Libro libro) {
		try(BufferedWriter escribir = Files.newBufferedWriter(ruta_archivo, StandardOpenOption.CREATE,StandardOpenOption.APPEND)){
			escribir.write(libro.getTitulo() + " , " + libro.getPaginas() + " , " + libro.getPrecio() + " , " + libro.getFecha() );
			escribir.newLine();
			return true;
			
		}catch(IOException e) {
			return false;
		}
		
	}
	
	public ArrayList<Libro> obtenerTodos() {
		
		ArrayList<Libro> lista = new ArrayList<>();
		
		try (BufferedReader leer = Files.newBufferedReader(ruta_archivo)){
			String linea;
			while((linea = leer.readLine()) !=null) {
				String [] datos = linea.split(" , ");
				String titulo = datos[0];
				int paginas = Integer.parseInt(datos[1]);
				double precio = Double.parseDouble(datos[2]);
				LocalDate fecha = LocalDate.parse(datos[3]);
				Libro libros1 = new Libro(titulo, paginas, precio, fecha);
				lista.add(libros1);
				
			}
			
			
			
		}catch(IOException e) {
		
		}
		return lista;
		
	}

	
}
