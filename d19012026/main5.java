package d19012026;
interface Example4{
    int show(int i,int j);
}
public class main5 {
    public static void main(String[] args) {
        Example4 e=(i,j)->{return i+j;};
        int v=e.show(5,10);
        System.out.println(v);
    }
}
