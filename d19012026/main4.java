package d19012026;
interface Example3{
    void show(int i,int j);
}
public class main4 {
    public static void main(String[] args) {
        Example3 e=(i,j)-> System.out.println(i+j);
            e.show(23,2);
    }
}
