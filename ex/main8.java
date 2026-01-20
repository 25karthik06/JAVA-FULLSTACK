package ex;

import java.util.Scanner;

public class main8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sum=1;
        int n=sc.nextInt();
        while(n>0){
            sum=sum*n;
            n--;
        }
        System.out.print(sum);
    }
}

