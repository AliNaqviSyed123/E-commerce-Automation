package AliWork;

public class Main {

	public static void main(String[] args) {
		String a = "Ali Shah Bukhari";
		//String b = new String("Shah");
		
		//String[] print = a.split(" ");
		String[] print = a.split("Shah");
		System.out.println(print[0]);
		System.out.println(print[1].trim());
		//System.out.println(print[2]);
		
		for(int i =a.length()-1; i>=0; i--) {
			
			System.out.println(a.charAt(i));
		}

	}

}
