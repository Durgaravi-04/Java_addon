package loops;

import java.util.Scanner;

public class LP6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = sc.nextInt();
        int sum = 0;

        for(int i = 0; i < count; i++){
            int num = sc.nextInt();
            int fact = 1;

            for(int j = 1; j <= num; j++){
                fact *= j;
            }

            sum += fact;
        }

        System.out.println(sum);
    }
}

