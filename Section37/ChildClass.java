package Section37;

public class ChildClass {

	public static void main(String[] args) {
		ParentClass par=new ParentClass();
		par.greeting();
		System.out.println(par.money);
		ChildClass ch2=new ChildClass();
		ch2.inChild();
	}
	
	public void inChild() {
		System.out.println("In child class");
	}
}

class ParentClass {
	
	int money=5;
	
	void greeting() {
		System.out.println("I am in parent");
	}

}
