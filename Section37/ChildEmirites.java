package Section37;

public class ChildEmirites extends ParentAircraft{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChildEmirites c = new ChildEmirites();
		c.engine();
		c.SafetyGuideLines();
		c.bodycolour();
	}

	@Override
	public void bodycolour() {
		// TODO Auto-generated method stub
		System.out.println("Red colour on the body");
	}

}
