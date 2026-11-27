package Week_4;

import java.util.HashSet;
import java.util.Scanner;

public class ContainsDuplicate {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size : ");
        int n = sc.nextInt();
        int[] num = new int[n];

        System.out.println("Enter the elements : ");

        for (int i = 0; i < num.length; i++) {
            num[i] = sc.nextInt();
        }

        System.out.println(containsDup(num));
    }

    public static boolean containsDup(int[] nums){
        HashSet<Integer> set = new HashSet<>();

        for(int n : nums){
            if(!set.add(n))
                return true;
        }
        return false;
    }
}
