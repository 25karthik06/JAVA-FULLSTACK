package d19012026;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class main6 {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,12,3,14,15,6,17,8,19,20);
        Stream<Integer> s1 = nums.stream();
        Stream<Integer>s2=s1.filter(n->n>10);
        Stream<Integer> s3 = s2.map(n->n*2);
        int result = s3.reduce(0,(c,e)->c+e);
        System.out.println(result);

    }
}
