package reverse;

import java.util.Scanner;

public class ReverseString1 {
public static void main(String[]args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter The String..");
	String str =sc.nextLine();
	//String star="Average";
	int len=str.length();
	System.out.println("..Original String..");
	System.out.println(str);
	System.out.println("..Reverse String..");
	for(int i=len-1;i>=0;i--) {
		char ch = str.charAt(i);
		System.out.print(ch);
		
	}
	
	sc.close();
	
	}
}
	
