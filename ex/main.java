package ex;

import java.util.HashMap;
import java.util.Map;

public class main {
    public static void main(String[] args) {
        Map<Integer,Integer> map=new HashMap<>();
        Map<Integer,Integer> map1=new HashMap<>();
        int[] arr1 ={1,2,5,4,1,2,6};
        int[] arr2 ={1,2,5,4,0,2,6};
        int a= arr1.length;
        int b= arr2.length;

            for(int i = 0; i< arr1.length; i++){
                if(map.containsKey(arr1[i])){
                    map.put(arr1[i],map.get(arr1[i])+1);
                }
                else {
                    map.put(arr1[i],1);
                }
            }

            for(int i = 0; i< arr2.length; i++){
                if(map1.containsKey(arr2[i])){
                    map1.put(arr2[i],map1.get(arr2[i])+1);
                }
                else {
                    map1.put(arr2[i],1);
                }
            }
            System.out.println(map);
            System.out.println(map1);
        if(map.equals(map1)){
            System.out.println("equal");
        }else {
            System.out.println("Not equal");
        }


    }
}
