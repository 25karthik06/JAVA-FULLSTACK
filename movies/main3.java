package movies;
class cakess implements Runnable{
    public void run() {
        System.out.println("Mixing"+Thread.currentThread().getId());
        System.out.println("Baking"+Thread.currentThread().getId());
        System.out.println("Decorating"+Thread.currentThread().getId());
    }
}
public class main3 {
    public static void main(String[] args) {
        for(int i=1;i<=4;i++){
            cake c=new cake();
            Thread t=new Thread(c);
            t.start();
        }
    }
}
