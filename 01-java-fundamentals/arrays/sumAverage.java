public class sumAverage{
    public static void main(String[] args){
        int[] marks = {75, 80, 85, 9, 95};

        int sum = 0;

        for(int i =0; i < marks.length; i++){
            sum+= marks[i];
        }

        double average = (double) sum / marks.length;

        System.out.println("your sum of marks is : " + sum);
        System.out.println("you average of marks is: " + average);


    }
}