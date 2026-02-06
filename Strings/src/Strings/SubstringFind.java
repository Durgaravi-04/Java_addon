package Strings;
public class SubstringFind
{
	public static void main(String[] args) {
	     String   str1  = "avvecnakept";
	     String str2     = "vecna";
	     char ch = str2.charAt(0);//v
	     
	     for(int i=0;i<str1.length();i++)
	     {
	         String temp="";
	         if(str1.charAt(i)==ch)
	         {
	            temp+=str1.charAt(i);//v
	             int k=1;
	             for(int j=i+1;j<str1.length();j++)
	             {
	                 if(k>=str2.length()||str2.charAt(k)!=str1.charAt(j))
	                 {
	                     break;
	                 }
	                 
	                 temp+=str1.charAt(j);
	                	 k++;
	                 
	             }
	             System.out.println(temp);
	             
	             
	         }
	     }
	     
	}
}
