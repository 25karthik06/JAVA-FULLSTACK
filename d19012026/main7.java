package d19012026;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class main7 {
    public static void main(String[] args){
                List<Integer> nums = Arrays.asList(1,2,3,4,5,6,7,8,9);//1,8,27,64,125,216,343,512,729
                Stream<Integer> s1 = nums.stream();
                Stream<Integer>s2=s1.map(n->(n*n*n));
                Stream<Integer> s3 = s2.filter(n->n%3==0);//27+216+729
                int result = s3.reduce(0,(c,e)->c+e);
                System.out.println(result);//972

    }
}
