package array1D;
import java.util.Arrays;
import java.util.Scanner;
public class SortArray {

	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		System.out.print("Enter the size of Array:");
		int n=in.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=in.nextInt();
		}
		//int[] arr= {21,3,21,34,22};
		System.out.println("Sorted Array:");
		Arrays.sort(arr);
//		for(int i=0;i<n;i++) {
//			System.out.println(arr[i]);
//		}
		System.out.print(Arrays.toString(arr));//to display array without for loop

	}

}
