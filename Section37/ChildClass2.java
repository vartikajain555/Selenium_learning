package Section37;

public class ChildClass2 extends Inherited{

	public static void main(String[] args) {
		ChildClass2 child=new ChildClass2();
		System.out.println(child.money);
		child.greeting();
	}
}

class Inherited {
	
	int money=5;
	
	void greeting() {
		System.out.println("I am in parent");
	}

}
