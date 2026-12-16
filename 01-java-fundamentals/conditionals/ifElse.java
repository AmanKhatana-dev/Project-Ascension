import java.util.Scanner;

public class ifElse{
    public static void main(String[] args){
        Scanner Sc = new Scanner(System.in);

        System.out.println("Customer Name: ");
        String CustomerName = Sc.nextLine();
        System.out.println("Age: ");
        int Age = Sc.nextInt();
        System.out.println("Monthly salary: ");
        double salary = Sc.nextDouble();
        System.out.println("Credit score: ");
        int credit = Sc.nextInt();
        System.out.println("Existing monthly EMI: ");
        double emi = Sc.nextDouble();
        System.out.println("Employment experience in years: ");
        int exp = Sc.nextInt();

        System.out.println("============Loan Application==============");
        System.out.println("Customer Name: " + CustomerName);
        System.out.println("Age: " + Age);
        System.out.println("Monthly salary: " + salary);
        System.out.println("Credit score: " + credit);
        System.out.println("Existing monthly EMI: " + emi);
        System.out.println("Employment experience in years: " + exp);
        System.out.println("========== LOAN DECISION ==============");

        // Rejected	Age below 21 or above 60
    // Rejected	Salary below ₹25,000
    // Rejected	Credit score below 650
    // Rejected	Experience below 1 year
    // Rejected	Existing EMI exceeds 40% of salary
    // Premium loan	Credit score ≥ 800 and salary ≥ ₹75,000
    // Gold loan	Credit score ≥ 750 and salary ≥ ₹50,000
    // Standard loan	All other eligible applicants

        double emiOnSalary = salary * 0.4;
        double emiRatio = (emi / salary) * 100;

        if(Age < 21 || Age > 60){
            System.out.println("Loan status rejected! Age should be below 60 or above 21 ");
            }else if(salary < 25000){
                System.out.println("Loan status rejected! Salary should be more than Rs. 25k ");
            }else if(credit < 650){
                System.out.println("Loan status Rejected! Credit score below 650 ");
            }else if(exp < 1){
                 System.out.println("Loan status Rejected! Experience below 1 year ");
            }else if (emi > emiOnSalary){
                System.out.println("Loan status  Rejected! Existing EMI exceeds 40% of salary");
            }else if(credit >= 800 && salary >= 75000){
                System.out.println("Loan Category: Premium ");
                System.out.println("Maximum Loan: Rs. "+ (salary * 25));
                System.out.println("Interest Rate: 8% ");
                System.out.printf("Existing EMI Ratio: %.2f%%%n " , emiRatio);
            }else if(credit >= 750 && salary >= 50000){
                System.out.println("Loan Category: Gold ");
                System.out.println("Maximum Loan: Rs. " + (salary * 20));
                System.out.println("Interest Rate: 10% ");
                System.out.printf("Existing EMI Ratio: %.2f%%%n " , emiRatio);
            }
        else {
                System.out.println("Loan Category: Standard ");
                System.out.println("Maximum Loan: Rs. " + (salary * 10));
                System.out.println("Interest Rate: 14% ");
                System.out.printf("Existing EMI Ratio: %.2f%%%n " , emiRatio);
            }


            System.out.println("==========================");

        
    
        






    }
}