package Section3;

import java.util.ArrayList;

public class Arraylist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//ArrayList <String> names = new ArrayList<String>();
		ArrayList <String> names = new ArrayList<>();
		names.add("vartika");
		names.add("ankit");
		names.add("garv");
		names.remove(1);
		//names.get(0);
		System.out.println(names.get(1));
		for(String name : names) {
			System.out.println(name);
		}
		

	}

}
