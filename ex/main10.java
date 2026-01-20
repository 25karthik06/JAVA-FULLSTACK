package ex;

import java.util.Scanner;

public class main10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a= sc.nextInt();
        int a1=a*a;
        int sum=0;

        while(a1>0){
            int c=a1%10;
            sum=sum+c;
            a1=a1/10;
        }
        if(sum==a){
            System.out.println("Neon:true");
        }else{
            System.out.println("Neon:false");
        }
        int temp1=a;
        int temp2=a;
        int sum1=0;
        int prod=1;
        if(temp1>10) {
            while (temp2 > 0) {
                int b2 = temp2 % 10;
                sum1 = sum1 + b2;
                temp2 = temp2 / 10;
            }
            while (temp1 > 0) {
                int b1 = temp1 % 10;
                prod = prod * b1;
                temp1 = temp1 / 10;
            }

//        System.out.println(sum1);
//        System.out.println(sum2);
            if (sum1 == prod) {
                System.out.println("Spy:true");
            } else {
                System.out.println("Spy:false");
            }
        }else{
            System.out.println("Spy:false");
        }
    }
}
