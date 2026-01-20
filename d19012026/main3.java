package d19012026;


interface Example1{
    void show();
}
public class main3 {
    public static void main(String[] args) {
        Example1 e=()->System.out.println("Hello world");
        e.show();
    }
}
