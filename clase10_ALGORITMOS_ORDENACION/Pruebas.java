package clase10_ALGORITMOS_ORDENACION;

import java.util.Arrays;

public class Pruebas {

	public static void main (String []args) {
		int[] datos = {0,32,50,82,36,12,15,30,100,82};

		String[] s = {"alba", "antonio","pepe","olga","ricardo","conchi","xavier","amador", "elvira", "luis"};

		String[] s2 = {"alba", "antonio","pepe","olga","ricardo","conchi","Xavier","amador", "elvira", "luis"};
		System.out.println("Podemos ver que la ordenación de los dos arrays no es la misma, "
				+ "esto se debe al uso de mayusculas y minúsuculas, pues el método compareTo usado en los "
				+ "algortimos de ordenación compara los strings en base al valor UNICODE de sus caracteres, no "
				+ "al oden alfabético tal y como lo conocemos y segun ese codigo unicode, las mayusculas tienen valores menores que las minusculas.");
		
		Ejemplo_bubble_sort ej1 = new Ejemplo_bubble_sort();
		Ejemplo_insercion ej2 = new Ejemplo_insercion();
		Ejemplo_seleccion ej3 = new Ejemplo_seleccion();
		
		
		System.out.println(Arrays.toString(ej1.sort(s)));
		System.out.println(Arrays.toString(ej1.sort(s2)));
		
	}
}
