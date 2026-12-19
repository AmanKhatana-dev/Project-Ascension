import java.util.Scanner;
public class Input{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int[] marks = new int[5];
        System.out.println("Enter your 5 marks: ");

        for(int i =0; i< marks.length; i++){
            marks[i] = sc.nextInt();
        }
        System.out.println("your arks are: ");

        for(int i= 0; i< marks.length; i++){
            System.out.println(marks[i]);
        }

        sc.close();

    }
}