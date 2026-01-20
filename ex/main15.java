package ex;

import java.util.HashMap;
import java.util.Map;

public class main15 {
    public static void main(String[] args) {
        Map<Integer,Integer> map= new HashMap<>();
        int[] arr={1,2,2,3};
        for (int i=0;i<arr.length;i++) {
            if (map.containsKey(arr[i])) {
                map.put(arr[i], map.get(arr[i]) + 1);
            } else {
                map.put(arr[i], 1);
            }
        }
        System.out.print(map);
    }
}

