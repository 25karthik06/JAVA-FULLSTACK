package ex;

import java.util.Scanner;

public class main5 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n1= sc.nextInt();
        int n2= sc.nextInt();
        int a=n1;
        int b=n2;
        while(n2!=0){
            int rem=n1%n2;
            n1=n2;
            n2=rem;
        }
        System.out.println("GCD:"+n1);
        System.out.println("LCM:"+((a*b)/n1));
    }
}
