package movies;
class cakes extends Thread{
    public void run(){
        System.out.println("Mixing"+Thread.currentThread().getId());
        System.out.println("Baking"+Thread.currentThread().getId());
        System.out.println("Decorating"+Thread.currentThread().getId());
    }
}
public class mains {
    public static void main(String[] args) {
        for(int i=0;i<5;i++){
            cakes c =new cakes();
            c.start();
        }
    }
}
