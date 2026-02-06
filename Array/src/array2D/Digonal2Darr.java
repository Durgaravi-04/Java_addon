package array2D;
import java.util.Scanner;
public class Digonal2Darr {

	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		System.out.print("Enter the Size:");
		int size=in.nextInt();
		int arr[][]=new int[size][size];
		for(int row=0;row<size;row++) {
			for(int col=0;col<size;col++) {
				arr[row][col]=in.nextInt();
			}
		}
		for(int row=0;row<size;row++) {
			for(int col=0;col<size;col++) {
				if(col+row==size-1) {
					System.out.println(arr[row][col]);
				}
			}
		}
		for(int row=0;row<size;row++) {
			for(int col=0;col<size;col++) {
				if(row==col) {
					System.out.println(arr[row][col]);
				}
			}
		}

	}

}
