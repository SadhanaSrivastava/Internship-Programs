package Week_5;

import java.util.Scanner;

public class RemoveDuplicates {

    public static int removeDup(int[] arr){
        if(arr.length == 0){
            return 0;
        }

        int i = 0;

        for (int j = 1; j < arr.length; j++){
            if(arr[i] != arr[j]){
                i++;
                arr[i] = arr[j];
            }
        }
        return i + 1;
    }

    static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);

        System.out.println("Enter array size : ");
        int n = sc.nextInt();
        int[] num = new int[n];

        System.out.println("Enter the Sorted Elements: ");

        for (int i = 0; i < num.length; i++) {
            num[i] = sc.nextInt();
        }
        int k = removeDup(num);

        System.out.println("Number of Unique Element : " + k);
        System.out.println("Array after removing Duplicates : ");

        for(int i = 0; i < k; i++){
            System.out.println(num[i] + " ");
        }

        sc.close();
    }
}
