package Week_4;

import java.util.HashSet;
import java.util.Scanner;

public class HappyNumber {

    public static boolean isHappy(int num) {

        HashSet<Integer> set = new HashSet<>();

        while (num != 1){
            if (!set.add(num))
                return false;
            int sum = 0;

            while (num > 0) {
            int rem = num % 10;
            sum += rem * rem;
            num /= 10;
            }
            num = sum;
        }
        return true;
    }

    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number : ");
        int n = sc.nextInt();

        if(isHappy(n))
            System.out.println( n + " is a Happy number");
        else
            System.out.println(n + " is not a Happy number");
    }
}
