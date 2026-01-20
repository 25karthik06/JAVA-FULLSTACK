package ex;

import java.util.*;
public class solution3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine().toLowerCase();
        String str2 = sc.nextLine().toLowerCase();
        Map<Character, Integer> map1 = new HashMap<>();
        Map<Character, Integer> map2 = new HashMap<>();
        if (str1.length() == str2.length()) {
            for (int i = 0; i < str1.length(); i++) {
                if (map1.containsKey(str1.charAt(i))) {
                    int count1 = map1.get(str1.charAt(i)) + 1;
                    map1.put(str1.charAt(i), count1);
                } else {
                    map1.put(str1.charAt(i), 1);
                }
            }
            for (int i = 0; i < str2.length(); i++) {
                if (map2.containsKey(str2.charAt(i))) {
                    int count2 = map2.get(str2.charAt(i)) + 1;
                    map2.put(str2.charAt(i), count2);
                } else {
                    map2.put(str2.charAt(i), 1);
                }
            }
             System.out.println(map1);
             System.out.println(map2);
            if (map1.equals(map2)) {
                System.out.println("Anagrams");
            } else {
                System.out.println("Not Anagrams");
            }
        } else {
            System.out.println("Not Anagrams");
        }
    }
}
