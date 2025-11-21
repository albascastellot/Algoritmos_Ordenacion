package clase10_ALGORITMOS_ORDENACION;

public class Ejemplo_bubble_sort {

	/**
	 * Intercambia dos posiciones en un array
	 * @param datos array de datos a ordenar
	 * @param i primera posicion a intercambiar
	 * @param j segunda posicion a intercambiar
	 */
	public void swap(String[] datos, int i, int j) {
		if(i==j)
			return;
		String si = datos[i];
		String sj = datos[j];
		datos[i] = sj;
		datos[j] = si;
	}
	
	
	/**
	 * Implementa el algoritmo de ordenación tipo burbuja (bubble sort)
	 * @param datos array de datos que se quiere ordenar
	 */
	public String[] sort (String[] datos) {
		boolean changed = false;
		do {
			changed = false;
			for(int i=0; i<datos.length-1; i++)
				if(datos[i].compareTo(datos[i+1])>0) {
					swap(datos,i,i+1);
					changed = true;
				}
		}while(changed);
		
		return datos;
	}
	
	
	
	
	
	
	
	
	
	
}
