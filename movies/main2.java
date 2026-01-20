package movies;
class chocolate extends Thread{
    public void run() {
       for (int i=0;i<5;i++){
           System.out.println("UPDATE DB");
           try {
               Thread.sleep(2000);
           } catch (InterruptedException e) {
               throw new RuntimeException(e);
           }
       }
    }
}
class cake extends Thread{
    public void run() {
        for (int i=0;i<5;i++){
            System.out.println(i);
        }
    }
}
public class main2 {
    public static void main(String[] args) throws InterruptedException {
        chocolate ch=new chocolate();
        cake c=new cake();
        ch.start();
        c.start();
        c.setPriority(10);;
        ch.join();
        ch.join();
        System.out.println("End of the program!!!");
    }
}
