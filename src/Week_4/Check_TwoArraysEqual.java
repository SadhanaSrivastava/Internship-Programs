package Week_4;

import java.util.HashMap;
import java.util.Scanner;

public class Check_TwoArraysEqual {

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
        System.out.println(checkEqualArr(arr1 , arr2));
    }

    public static boolean checkEqualArr(int[] first, int[] second){

        HashMap<Integer, Integer> map1 = new HashMap<>();
        HashMap<Integer, Integer> map2 = new HashMap<>();

        if(first.length != second.length)
            return false;

        for(int num : first){
            map1.put(num, map1.getOrDefault(num, 0) + 1);
        }

        for(int num : second){
            map2.put(num, map2.getOrDefault(num , 0) + 1);
        }
        return map1.equals(map2);
    }
}
