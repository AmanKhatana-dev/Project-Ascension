import java.util.Scanner;

public class AssignmentOperators{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter initial value of a : ");
        int a = sc.nextInt();

        a+= 5;
        System.out.println("a = " + a);

        a -= 3;
        System.out.println("a = "+ a);

        a *= 2;
        System.out.println("a = " + a);

        a /= 4;
        System.out.println("a = " + a);

        a %= 5;

        System.out.println("a = " + a);


    }
}