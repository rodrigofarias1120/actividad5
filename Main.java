package actividad5;

public class Main {

	
	public static void main(String[] args) {
		
		Libro libro1 = new Libro();
		
		libro1.setAutor("rodrigo");
		libro1.setEjemplares(2);
		libro1.setISBN(489573);
	    libro1.setTitulo("gato con botas");
	    
	    libro1.Prestamo();
	    libro1.Prestamo();
	    libro1.Prestamo();
	    
	    System.out.println("Mostrando datos del libro 1: ");
	    libro1.MostrarDatos();
	    
	    Libro libro2 = new Libro("harry potter","vivi", 45456, 4);
		
	    System.out.println("Mostrando datos del libro 2: ");
	    libro2.MostrarDatos();
	    
	    
	    
	    
	    Libro libro3 = new Libro(libro2);
		
	    libro3.setEjemplares(3);
	    System.out.println("Mostrando datos del libro 3: ");
	    libro3.MostrarDatos();
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	}
	
	
	
	
}
