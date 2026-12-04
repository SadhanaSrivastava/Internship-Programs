package Week_5;

import java.util.Arrays;
import java.util.Scanner;

public class TwoSum {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter "+n+" Elements : ");
        for( int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the Target : ");
        int target = sc.nextInt();

        if(twoSum(arr, target)){
            System.out.println("Sums are present");
        }
        else {
            System.out.println("Sums are not present");
        }
    }

    public static boolean twoSum(int arr[], int target) {
        // code here
        Arrays.sort(arr);
        int i = 0;
        int j = arr.length - 1;

        while(i < j){
            int sum = arr[i] + arr[j];

            if(sum == target){
                return true;
            }
            else if (sum < target){
                i++;
            }
            else
                j--;
        }
        return false;
    }
}
