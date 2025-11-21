package clase10_ALGORITMOS_ORDENACION;

public class Ejemplo_seleccion {

	public void swap(String[] datos, int i, int j) {
		if(i==j)
			return;
		String si = datos[i];
		String sj = datos[j];
		datos[i] = sj;
		datos[j] = si;
	}
	
	public int minimo(String[]datos, int a, int z) {
		int posicionMinimo = a;
		for(int i=a; i<z;i++) {
			if(datos[i].compareTo(datos[posicionMinimo])<0)
				posicionMinimo = i;
		}
		return posicionMinimo;
	}
	
	public String[] sort (String[]datos) {
		for(int i=0; i<datos.length-1;i++) {
			int j=minimo(datos,i,datos.length);
			swap(datos,i,j);
		}
		return datos;
	}
}
