package array2D;

public class SubString {

	public static void main(String[] args) {
		String str="abcdefg";
		String str2="cde";
		String temp="";
		boolean isTrue=false;
		
		for(int i=0;i<str.length();i++) {
			temp="";
			for(int j=i;j<str.length();j++) {
				temp+=str.charAt(j);
				if(temp.equals(str2)) {
					isTrue=true;
					System.out.print(temp);//i
				}
			}
			if(isTrue) {
				break;
			}
		}
		
	}

}
//trim,repeat,