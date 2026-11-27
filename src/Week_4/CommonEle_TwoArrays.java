package Week_4;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

public class CommonEle_TwoArrays {
    public static int[] CommonEleBetnTwoArrays(int[] arr1, int[] arr2){

        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();

        for(int num : arr1){
            set1.add(num);
        }

        for(int num : arr2){
            set2.add(num);
        }

        int answer1 = 0;
        int answer2 = 0;

        for(int num : arr1){
            if(set2.contains(num))
                answer1++;
        }

        for(int num : arr2){
            if( set1.contains(num))
                answer2++;
        }
        return new int[]{answer1, answer2};
    }

    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length of first array: ");
        int n1 = sc.nextInt();
        System.out.println("Enter the elements : ");
        int[] arr1 = new int[n1];
        for (int i = 0; i < arr1.length; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.println("Enter the length of second array: ");
        int n2 = sc.nextInt();
        System.out.println("Enter the elements : ");
        int[] arr2 = new int[n2];
        for (int i = 0; i < arr2.length; i++) {
            arr2[i] = sc.nextInt();
        }

        System.out.println("Common Elements are : " + Arrays.toString(CommonEleBetnTwoArrays(arr1,arr2)));
    }
}
