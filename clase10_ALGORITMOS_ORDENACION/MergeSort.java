package clase10_ALGORITMOS_ORDENACION;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MergeSort {

	public String[] sort (String[] datos) {
		List<String> list = new ArrayList<>();
		Collections.addAll(list, datos);
		sort(list);
		String[] ordenado = list.toArray(datos); //convertir la coleccion list en un array
		return ordenado;
	}
	
	private void sort (List<String> list) {
		if(list.size()<2)
			return;
		int m=list.size()/2;
		
		List<String> izq = new ArrayList<>(list.subList(0, m));
		List<String> der = new ArrayList<>(list.subList(m, list.size()));
		
		sort(izq);
		sort(der);
		
		list.clear();
		
		while(izq.size()>0 && der.size()>0) {
			String si = izq.get(0);
			String sd = der.get(0);
			if(si.compareTo(sd)<0)
				list.add(izq.remove(0));
			else
				list.add(der.remove(0));
		}
		//una vez que una de las dos sublistas ya se ha quedado vacía, se añade todo lo que quede en la otra sublista (que ya estará ordenado)
		list.addAll(izq);
		list.addAll(der);
	}
}
