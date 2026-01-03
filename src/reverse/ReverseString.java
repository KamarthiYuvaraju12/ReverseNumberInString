package reverse;

public class ReverseString {
	public static void main(String []args) {
		String str="Yuvaraju";
		System.out.println("original String..."+str);
		StringBuffer sb = new StringBuffer(str);
		System.out.println("reverse string..."+sb.reverse());
		
	}
}
