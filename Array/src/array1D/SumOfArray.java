
package array1D;
import java.util.Scanner;
public class SumOfArray {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		System.out.print("Enter the size of n:");
		int size=in.nextInt();
		int sum=0;
		int[] arr= new int[size]; 
		for(int i=0;i<size;i++) {
			arr[i]=in.nextInt();
		}
		for(int i=0;i<size;i++) {
			 sum=sum+arr[i];
		}
		System.out.print("Sum:"+sum);
		in.close();
	}

}
