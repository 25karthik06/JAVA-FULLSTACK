package ex;

import java.util.Scanner;

public class main9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sum=0;
        int n=sc.nextInt();
        int temp=n;
        while(temp>0){
            int rem=temp%10;
            int pow=rem*rem*rem;
            sum=sum+pow;
            temp=temp/10;
        }
        if(n==sum){
            System.out.println("Armstrong");
        }else{
            System.out.println("Not Armstrong");
        }
    }
}
