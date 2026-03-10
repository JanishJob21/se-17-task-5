package tuesday;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class collection {
	public static void main(String[] args) {
		List<String> list = new ArrayList<>();
		list.add("A");
		list.add("B");
		list.add("C");
		
		List<String> sublist = new ArrayList<String>(list.subList(1, 3));
		Iterator it = sublist.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());

		}
		System.out.println(sublist);
		System.out.println(list.add("d"));


	}

}
