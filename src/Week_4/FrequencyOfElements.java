package Week_4;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FrequencyOfElements {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size : ");
        int n = sc.nextInt();
        int[] num = new int[n];

        System.out.println("Enter the elements : ");

        for (int i = 0; i < num.length; i++) {
            num[i] = sc.nextInt();
        }
        elementCount( num );

    }

    public static void elementCount(int[] arr){

        Map<Integer, Integer> map = new HashMap<>();

        for(int num : arr){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for(int key : map.keySet()){
            System.out.println(key + " : " + map.get(key));
        }
    }
}
