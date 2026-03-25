/**package Section37;

public class AustralianTraffic implements CentralTraffic{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//AustralianTraffic a = new AustralianTraffic();
		a.redStop();
		a.greenGo();
		a.flashYellow();

	}

	@Override
	public void greenGo() {
		// TODO Auto-generated method stub
		System.out.println("green go implemented");
	}

	@Override
	public void redStop() {
		// TODO Auto-generated method stub
		System.out.println("red stop implemented");
		
	}

	@Override
	public void flashYellow() {
		// TODO Auto-generated method stub
		System.out.println("flash yellowimplemented");
		
	}

}
**/

package Section37;

import Section3.CentralTraffic1;

public class AustralianTraffic implements CentralTraffic1{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CentralTraffic1 a = new AustralianTraffic();
		a.redStop();
		a.greenGo();
		a.flashYellow();
		AustralianTraffic at = new AustralianTraffic();
		at.walkonSymbol();

	}

	@Override
	public void greenGo() {
		// TODO Auto-generated method stub
		System.out.println("green go implemented");
	}
	public void walkonSymbol() {
		System.out.println("walking");
	}

	@Override
	public void redStop() {
		// TODO Auto-generated method stub
		System.out.println("red stop implemented");
		
	}

	@Override
	public void flashYellow() {
		// TODO Auto-generated method stub
		System.out.println("flash yellowimplemented");
		
	}

}

