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
	    libro1.Devolucion();
	    
	    
	    
	    
	    
	    System.out.println("Mostrando datos del libro 1: ");
	    libro1.MostrarDatos();
	    
	    Libro libro2 = new Libro("harry potter","vivi", 45456, 4);
		
	    System.out.println("Mostrando datos del libro 2: ");
	    libro2.MostrarDatos();
	    
	    
	    
	    
	    Libro libro3 = new Libro(libro2);
		
	    libro3.setEjemplares(3);
	    System.out.println("Mostrando datos del libro 3: ");
	    libro3.MostrarDatos();
	    
	    
	    
	    Libro libro4 = new Libro("pinocho","miriam", 45446, 2);
	   

	    
	    System.out.println("Mostrando datos del libro 4: ");
	    libro4.MostrarDatos();
	    
	   
	        
	       
	    Libro libro5 = new Libro("pablito clavo un clavito","pablito", 85456, 1);
	    
	    System.out.println("Mostrando datos del libro 5: ");
	    libro5.MostrarDatos();
	    
	   
	    
	          
	    Libro libro6 = new Libro("zeus","kratos", 45346, 1);
	    
	   
	    
	    System.out.println("Mostrando datos del libro 6: ");
	    libro6.MostrarDatos();

	    
	   
	    
	    
	    
	    
	    
	    
	    
	    
	    Libro libro7 = new Libro("hercules","coliseo", 78456, 2);

	    
	    System.out.println("Mostrando datos del libro 7: ");
	    libro7.MostrarDatos();
	    
	    
	    
	    
	    
	    
	    
	    
	    
	}
	
	
	
	
}
