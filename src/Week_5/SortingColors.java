package Week_5;

import java.util.Arrays;
import java.util.Scanner;

public class SortingColors {

    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements (0, 1, 2):");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        sortColors(arr);

        System.out.println(Arrays.toString(arr));

        sc.close();
    }

    public static void sortColors(int[] arr){

        int left = 0;
        int right = arr.length - 1;

        for(int i = 0; i <= right; i++){

            if(arr[i] == 0){
                int temp = arr[i];
                arr[i] = arr[left];
                arr[left] = temp;

                left++;
            } else if (arr[i] == 2) {
                int temp = arr[i];
                arr[i] =arr[right];
                arr[right] = temp;

                right--;
                i--;

            }
        }
    }
}
