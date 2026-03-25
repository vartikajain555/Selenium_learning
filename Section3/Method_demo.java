package Section3;

public class Method_demo {
	public static void main(String[] args) {
		Method_demo d = new Method_demo();
		String name = d.getData();//whatever method is returning we are capturing it into the name(i.e vartika)
		System.out.println(name);// then printing the returning value
		 
		// method created in another class and accessing here 
		MethodDemo2 d1 = new MethodDemo2();
		d1.getUserData();
		// not need to create an object as method marked as static
		getData1();
	}
	// this method is not returning anything
	/**public void getData() {
		System.out.println("Hello World");
	}
**/
	// this method is returning value
	public String getData() {
		System.out.println("hello world");
		return "vartika";
	}
	 
	// accessing method without creating object
	public static String getData1() {
		System.out.println("hello world");
		return "vartika";
	}
}
