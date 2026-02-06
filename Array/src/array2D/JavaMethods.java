package array2D;

public class JavaMethods {
	public static void main(String[] args) {
		String str="This is a String";
		//split
		String[] str1 = str.split(" ");
		for (int i = str1.length-1; i >=0; i--) {
		    System.out.println(str1[i]);
		}
		//repeat
		 String cardnum = "1234 5678 9012 3456";
	        String[] parts = cardnum.split(" ");
	        for (int i = 0; i < 1; i++) {
	            parts[i] = "*".repeat(4); 
	        }
	        String hiddenCard = String.join(" ", parts);
	        System.out.println("Hidden Card Number: " + hiddenCard);
	    }
}
