package actividad5;

public class Libro {

	
	String Titulo, Autor;
	int ISBN, Ejemplares;
	
	
	
	
	
	
	
	public Libro() {
		
	}







	public Libro(String titulo, String autor, int iSBN, int ejemplares) {
	
		Titulo = titulo.toUpperCase();
		Autor = autor;
		ISBN = iSBN;
		Ejemplares = ejemplares;
	}
	
	
	public String getTitulo() {
		return Titulo;
	}







	public void setTitulo(String titulo) {
		Titulo = titulo.toUpperCase();
	}







	public String getAutor() {
		return Autor;
	}







	public void setAutor(String autor) {
		Autor = autor;
	}







	public int getISBN() {
		return ISBN;
	}







	public void setISBN(int iSBN) {
		ISBN = iSBN;
	}







	public int getEjemplares() {
		return Ejemplares;
	}







	public void setEjemplares(int ejemplares) {
		Ejemplares = ejemplares;
	}



public boolean Prestamo() {
	
	if(Ejemplares >= 1) {
		Ejemplares = Ejemplares -= 1;
		System.out.println("Prestamo aceptado.....");
		return true;
	}
	else {
	
		System.out.println("Llegaste al limite....");
		System.out.println("-----------------");
		System.out.println("No se puede entregar");
		
		return false;
	}
	
}

private boolean Devolucion() {
	Ejemplares = Ejemplares += 1;
	
	return true;
}


	
public String toString() {
	return "Libro [Titulo=" + Titulo + ", Autor=" + Autor + ", ISBN=" + ISBN + ", Ejemplares=" + Ejemplares + "]";
}

public void MostrarDatos() {
	System.out.println(toString());
	
}





	public Libro(Libro copia) {
		Titulo = copia.Titulo;
		Autor = copia.Autor;
		ISBN = copia.ISBN;
		Ejemplares = copia.Ejemplares;
		
		
	}
	
	
	
	
	
	
}
