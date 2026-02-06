package operation;

import java.util.Scanner;

public class OP3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);

        String result = ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) 
                        ? "Alphabet" 
                        : "Not an Alphabet";

        System.out.println(result);
    }
}

