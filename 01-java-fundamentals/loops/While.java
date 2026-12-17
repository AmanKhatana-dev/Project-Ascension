import java.util.Scanner;

public class While{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number you want to count till: ");
        int maximum = sc.nextInt();
        int i = 1;

        while(i <= maximum){
            System.out.println(i);
            i++;
        }
    }
}