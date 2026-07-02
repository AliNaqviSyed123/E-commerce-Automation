package AliWork;

public class Methods {
	public static void main(String[] args) {
		
		Methods m = new Methods();
		String x = m.getdata();
		System.out.println(x);
		
		String y = getdata1();
		System.out.println(y);
	}
	public String getdata() {
		System.out.println("Ali shah");
		return "bukhari";
	}
	
	public static String getdata1() {
		System.out.println("Ali shah");
		//return "bukhari";
		return null;
	}


}
