package d19012026;

interface Example{
    void show();
}
public class main2 {
    public static void main(String[] args) {
        Example e=new Example() {
            public void show(){
                System.out.println("Hello world");
            }
        };
        e.show();
    }
}
