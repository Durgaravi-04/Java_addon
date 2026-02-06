
package array1D;
import java.util.Scanner;
public class ProductOfArray {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		System.out.print("Enter the size of n:");
		int size=in.nextInt();
		int pro=1;
		int[] arr= new int[size]; 
		for(int i=0;i<size;i++) {
			arr[i]=in.nextInt();
		}
		for(int i=0;i<size;i++) {
			 pro=pro+arr[i];
		}
		System.out.print("Product:"+pro);
		in.close();
	}

}
