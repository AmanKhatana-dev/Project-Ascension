import java.util.Scanner;

public class ternaryOperators{
    public static void main(String[] main){
        Scanner Sc = new Scanner(System.in);

        System.out.println("First Interger: ");
        int a = Sc.nextInt();
        System.out.println("Second Integer: ");
        int b = Sc.nextInt();

        int c = (a > b)? a : b ;

        System.out.println(c);

    }
}