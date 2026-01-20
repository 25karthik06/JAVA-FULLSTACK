package movies;
class cakecounter{
    int cakecount=0;
    public synchronized void cakecounter(){
        cakecount++;
    }
}
class team implements Runnable{
    cakecounter cc;
    team(cakecounter cc){
        this.cc=cc;
    }
    public void run() {
        for (int i=1;i<=1000;i++){
            cc.cakecounter();
        }
    }
}
public class main1 {
    public static void main(String[] args) throws InterruptedException {
        cakecounter cc=new cakecounter();
        Thread t1=new Thread(new team(cc));
        Thread t2=new Thread(new team(cc));
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(cc.cakecount);
    }
}
