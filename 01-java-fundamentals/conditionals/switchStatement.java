import java.util.Scanner;
public class switchStatement{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any number between 1 to 3: ");
        int number = sc.nextInt();

        switch(number){
            case 1:
                System.out.println("you are good!!");
                break;

            case 2:
                System.out.println("you chose two, may i ask why not one , try again!!");
                break;

            case 3:
                System.out.println("Loser!!");

            default:
                System.out.println("Why you didn't selected an Integer between 1 to 3 ??");
        }

    sc.close();
    }
}