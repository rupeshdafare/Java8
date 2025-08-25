import java.util.Arrays;

public class MethodRefrence {
    public static void print(String s) {
        System.out.println(s);
    }

    public static void nullll(int a)
    {

    }

    public static void main(String[] args) {
        String[] names = {"Geek1", "Geek2", "Geek3"};
        int num=10;

        
         Arrays.stream(names).forEach(MethodRefrence::print);
         
        
    }
}