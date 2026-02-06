package Strings;

public class StringBufferMethods {

	public static void main(String[] args) {
		StringBuffer str1=new StringBuffer("Hello");
		StringBuffer str2=new StringBuffer("World");
		StringBuffer str3=new StringBuffer("Hello");
		System.out.println(str1.append(str2)+ "- "+ str1);
		System.out.println(str1.equals(str3));
		System.out.println(str1==str3);
		System.out.println(str3.reverse());
		System.out.println(str1.capacity());
		System.out.println(str2.replace(0,2,"Woo"));
	}

}
