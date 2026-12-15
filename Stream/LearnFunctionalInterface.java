package Stream;


@FunctionalInterface
interface Calculate{
    int cal(int a,int b);
}
public class LearnFunctionalInterface{
    public static void main(String[] args){
        System.out.println("Hello");
        Calculate add = ((a, b) -> a+b);
        System.out.println(add.cal(10,20));
    }
}