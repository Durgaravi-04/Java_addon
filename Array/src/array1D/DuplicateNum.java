package array1D;

public class DuplicateNum {
	public static void main(String[] args) {
		int arr1[]= {10,5,1,5,5,10};
		boolean isduplicate=false;
		int[] arr2=new int[arr1.length];
		for(int i=0;i<arr1.length;i++) {
			for(int j=i+1;j<arr1.length;j++) {
				if(arr1[i]==arr1[j]) {
					arr2[j]=1;
					arr2[i]=1;
				}
			}
		}
		for(int i=0;i<arr2.length;i++) {
				if(arr2[i]==1  ) {
					for(int j=0;j<i;j++) {
						if(arr1[i]==arr1[j]) {
							isduplicate=true;	
							break;
						}
					}
					if(!isduplicate)
						System.out.println(arr1[i]);
				}
		}	
		
	}
}
