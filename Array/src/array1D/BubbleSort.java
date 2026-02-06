package array1D;

import java.util.*;

public class BubbleSort {
	static void sort(int[] arr) {
		for(int i=0;i<arr.length-1;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]>arr[j]) {//swap
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
	}
	public static void main(String[] args) {
	int arr[]= {1,45,23,16,9};
	sort(arr);
	System.out.println(Arrays.toString(arr));
	}
	
}
