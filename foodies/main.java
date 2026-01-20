package foodies;

import java.util.Scanner;

abstract class fooditem{
    String item;
    double tax;
    public void welcome(){
        System.out.println("Thank you for you are coming.");
    }

}
class vegfood extends fooditem{


    public void category(){
        this.item=item;
        System.out.println("1.Paneer Butter Masala   "+250);
        System.out.println("2.Veg Biryani            "+200);
        System.out.println("3.Dal Makhani            "+180);
    }
    public void tax(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your veg item no:");
        int vegno=sc.nextInt();
        System.out.println("======================================");
        this.tax = tax;
        if(vegno==1){
            System.out.println("Paneer Butter Masala     "+250);
            System.out.println("Tax for no Veg)          "+tax);
            System.out.println("Total Price:             "+(tax+250));
        } else if (vegno==2) {
            System.out.println("Veg Biryani              "+200);
            System.out.println("Tax for no Veg)          "+tax);
            System.out.println("Total Price:             "+(tax+200));
        } else if (vegno==3) {
            System.out.println("Dal Makhani              "+180);
            System.out.println("Tax for no Veg)          "+tax);
            System.out.println("Total Price:             "+(tax+180));
        }else {
            System.out.println("invalid number...!");
        }
    }

}
class Nonvegfood extends fooditem{

    public void category(){
        System.out.println("1.Chicken Biryani        "+300);
        System.out.println("2.Mutton Biryani         "+400);
        System.out.println("3.Fish Fry               "+350);

    }
    public void tax(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your non-veg item no:");
        int nvegno=sc.nextInt();
        System.out.println("======================================");
        if(nvegno==1){
            System.out.println("Chicken Biryani          "+300);
            double tax=(300*0.18);
            System.out.println("Tax (18% on Non-Veg)     "+tax);
            System.out.println("Total Price:             "+(tax+300));
        } else if (nvegno==2) {
            System.out.println("Mutton Biryani           "+400);
            double tax=(400*0.18);
            System.out.println("Tax (18% on Non-Veg)     "+tax);
            System.out.println("Total Price:             "+(tax+400));
        } else if (nvegno==3) {
            System.out.println("Fish Fry                 "+350);
            double tax=(350*0.18);
            System.out.println("Tax (18% on Non-Veg)     "+tax);
            System.out.println("Total Price:             "+(350+tax));
        }else {
            System.out.println("invalid number...!");
        }
    }

}
public class main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        vegfood vg=new vegfood();
        Nonvegfood ng=new Nonvegfood();
        System.out.println("Enter your category");
        System.out.println("1.veg");
        System.out.println("2.Non-veg");
        System.out.print("Enter your category No:");
        int item=sc.nextInt();
        if(item==1){
            vg.category();
            vg.tax();
            System.out.println("======================================");
        } else if (item==2){
            ng.category();
            ng.tax();
            System.out.println("======================================");
        }else{
            System.out.println("invalid number...!");
        }
        vg.welcome();
    }
}
