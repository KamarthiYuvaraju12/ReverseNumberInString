package reverse;
import java.util.*;
public class ReverseNumber {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number..");
		int num=sc.nextInt();
		int orgnumber=num;
		int rev=0;
		while(orgnumber!=0) {
			rev=rev*10+orgnumber%10;
			orgnumber=orgnumber /10;
			
		}
		System.out.println(rev);
		sc.close();
	}

}
