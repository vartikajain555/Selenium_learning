package Section3;

public class StringInJava {
	public static void main(String[] args) {
		String s = "Rahul Shetty Academy";
		String[] splitarr = s.split("Shetty");
		System.out.println(splitarr[0]);
		System.out.println(splitarr[1]);
		System.out.println("**********");
		System.out.println(splitarr[1].trim());
		//System.out.println(splitarr[2]);
		// to print all character of string
		//for(int i= 0;i<s.length();i++) {
			//System.out.println(s.charAt(i));
		//}
		
		// to print string in a reverse order
		for(int i= s.length()-1;i>0;i--) {
			System.out.println(s.charAt(i));
		}
	} 

}
