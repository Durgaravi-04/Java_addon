package Strings;
import java.util.Scanner;
public class SP1 {

	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		String str=in.nextLine();
		//System.out.println(str);
		for(int i=0;i<str.length();i++) {
			System.out.print(str.charAt(i)+" ");	
		}
		in.close();
	}

}
