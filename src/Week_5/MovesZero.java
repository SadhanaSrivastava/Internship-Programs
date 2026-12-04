package Week_5;

import java.util.Arrays;
import java.util.Scanner;

public class MovesZero {

    public static void moveZeroes(int[] arr) {

        int i = 0;

        for (int j = 0; j < arr.length; j++) {

            if (arr[j] != 0) {

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                i++;
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter "+ n +" elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        moveZeroes(arr);

        System.out.println("Array after moving zeroes:");

        System.out.println(Arrays.toString(arr));

        sc.close();
    }
}
