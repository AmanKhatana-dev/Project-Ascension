import java.util.Scanner;

public class UserInput{
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);

        
        System.out.println("What is Your Name?: ");
        String name = sc.nextLine();
        
        System.out.println("Where do you Live?: ");
        String address = sc.nextLine();

        System.out.println("What is your age?");
        int age = sc.nextInt();
        sc.nextLine();
        
        System.out.println("what designation you are here for? ");
        String designation = sc.nextLine();
        
        System.out.println("What is your hobby? ");
        String hobby= sc.nextLine();
        
        System.out.println("Anything else you want to add in about yourself?" );
        String anything = sc.nextLine();
        

        System.out.println("Your name is " + name +" and your address where you live is "+ address +", you applied for a job role " + designation + "you shared you like doing " + hobby +"which is your hobby correct! " + anything + "and you mentioned this at last");
        sc.close();

        


    }
}

