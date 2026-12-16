import java.util.Scanner;
public class nestedIfElse{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter age to know your puberty: ");
        int age = sc.nextInt();

        if(age > 10){
            if(age < 19){
                System.out.println("Teenager");
            }else{
                System.out.println("Adult");
            }
        }else{
            System.out.println("kid");
        }


    }
}