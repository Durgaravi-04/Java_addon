package array1D;

import java.util.Scanner;
import java.util.Arrays;
public class MinMaxArray {

	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		System.out.print("Enter the size of Array:");
		int n=in.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=in.nextInt();
		}
		//System.out.println(Arrays.toString(arr));
		int max=arr[0],min=arr[0];
		for(int i=0;i<n;i++) {
			if(max<=arr[i])
				max=arr[i];
			
			if(min>=arr[i])
				min=arr[i];
		}
		System.out.println("Min:"+min);
		System.out.println("Max:"+max);
	}

}
