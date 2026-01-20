package ex;

import java.util.*;

public class main14 {
    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        int n=sc.nextInt();

        Map<Integer,Integer> map= new HashMap<>();
//        int[] arr=new int[n];
//        for(int i=1;i<=n;i++){
//            arr[i]=sc.nextInt();
//        }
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

