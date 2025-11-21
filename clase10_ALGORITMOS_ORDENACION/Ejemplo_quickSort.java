package clase10_ALGORITMOS_ORDENACION;

public class Ejemplo_quickSort {

	public void swap(String[] datos, int i, int j) {
		if(i==j)
			return;
		String si = datos[i];
		String sj = datos[j];
		datos[i] = sj;
		datos[j] = si;
	}
	
	private void sort (String[] datos, int a, int z) {
		if(z<=a)
			return;
		String pivot = datos[(a+z)/2];
		int izq = a;
		int der = z-1;
		
		while(izq<=der) {
			while(datos[izq].compareTo(pivot)<0)
				izq++;
			while(datos[der].compareTo(pivot)>0)
				der--;
			if(izq<=der)
				swap(datos, izq++, der--);
		}
		sort(datos, a, der+1);
		sort(datos, izq, z);
	}
	
	//metodo fachada
	public void sort (String[]datos) {
		sort (datos,0,datos.length);
	}
}
