package ex;

import java.util.Scanner;

public class main13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] num=new int[n];
        for(int i=0;i<=n-1;i++){
            num[i]=sc.nextInt();
        }
        for(int i=0;i<=n-1;i++){
            System.out.print(num[i]+" ");
        }
        System.out.println();
        for(int i=num.length-1;i>=0;i--){
            System.out.print(num[i]+" ");
        }
    }
}
