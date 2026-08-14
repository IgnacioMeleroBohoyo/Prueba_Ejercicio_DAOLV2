package Ejercicio_DAOLV2;
import java.util.Scanner;
import java.time.LocalDate;
import java.util.ArrayList;

public class Menu {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int opcion;
		
		do {
			System.out.println("\n---MENU DE INTERACCIÓN-----");
			System.out.println("1. Añadir un libro: ");
			System.out.println("2. Mostrar los libros: ");
			System.out.println("3. Salir.");
			opcion = sc.nextInt();
			sc.nextLine();
			
			switch(opcion) {
			case 1:
				añadir();
				
				break;
			case 2:
				mostrar();
				break;
			case 3:
				System.out.println("Saliendo del programa...");
			break;
			
			
			
			}
			
		}while(opcion !=3);
		
		

	}

	private static void añadir() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce el nombre del libro que quiere añadir: ");
		String nombre = sc.nextLine();
		
		System.out.println("Introduce las paginas del libro:");
		int paginas = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Introduce el precio del libro: ");
		double precio = sc.nextDouble();
		sc.nextLine();
		
		System.out.println("Escribe la fecha del libro: ");
		LocalDate fecha = LocalDate.parse(sc.nextLine());
		
		Libro libro1 = new Libro(nombre, paginas, precio, fecha);
		LibroDAO dao = new LibroDAO();	
		boolean resultado = dao.guardarArchivo(libro1);
		
		if(resultado) {
			System.out.println("Se guardo");
		}else {
			System.out.println("no se guardo");
		}
		
		
	}

	private static void mostrar() {						
		LibroDAO dao = new LibroDAO();				
		ArrayList<Libro> misLibros= dao.obtenerTodos();
		
		if(misLibros.isEmpty()) {
			System.out.println("No hay libros guardados");
			
		}else {		
		for(Libro l : misLibros) {
			System.out.println("Titulo: " + l.getTitulo() + " , " + l.getPaginas() + " , " + l.getPrecio() + " , " + l.getFecha());
		}
		}
		
		
	}

}
