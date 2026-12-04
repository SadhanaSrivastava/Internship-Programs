package Week_5;

import java.util.Arrays;
import java.util.Scanner;

public class Squares_SortedArray {

    public static int[] sortedSquares(int[] arr){
        int n = arr.length;

        int[] res = new int[n];

        int left = 0;
        int right = n - 1;

        int index = n - 1;

        while(left <= right) {
            int leftsquare = arr[left] * arr[left];
            int rightsquare = arr[right] * arr[right];
            if(leftsquare > rightsquare){
                res[index] = leftsquare;
                left++;
            }
            else {
                res[index] = rightsquare;
                right--;
            }

            index--;
        }
        return res;
    }


    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size :");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter "+ n +" sorted array elements :");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] result = sortedSquares(arr);

        System.out.println("Sorted Square Array :");

        System.out.println(Arrays.toString(result));

        sc.close();
    }

}
