package Week_4;

import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Scanner;

public class Majority_Elements {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of first array: ");
        int n = sc.nextInt();
        System.out.println("Enter the elements : ");
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Majority Element is : " + majorityEle(arr));
    }

    public static int majorityEle(int[] arr){
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : arr){
            map.put(num, map.getOrDefault(num,0) + 1);

            if(map.get(num) > arr.length / 2){
                return num;
            }
        }
        return -1;
    }
}
