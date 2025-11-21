package clase10_ALGORITMOS_ORDENACION;

public class Ejemplo_insercion {

	private void inserta (String[] datos, int z, String v) {
		int j=z;
		while(j>0 && v.compareTo(datos[j-1])<0)
			j--;
		System.arraycopy(datos, j, datos, j+1, z-j);
		datos[j]=v;
	}
	
	
	public String[] sort (String[] datos) {
		for(int i=0; i<datos.length; i++)
			inserta(datos,i,datos[i]);
		return datos;
	}
	
	
}
