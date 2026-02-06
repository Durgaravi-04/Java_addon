package array1D;
import java.util.Scanner;
public class CreatingAnArray {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		System.out.print("Enter the size of n:");
		int size=in.nextInt();
		int[] arr= new int[size]; 
		for(int i=0;i<size;i++) {
			//System.out.print("Enter the Input "+i+":");
			arr[i]=in.nextInt();
		}
		for(int i=0;i<size;i++) {
			 System.out.print(arr[i]+" ");
		}
		in.close();
	}

}
