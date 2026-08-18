import java.util.Scanner;
public class BankApplication {
    public static void main(String[] args) {
        Scanner doc =new Scanner(System.in);
        String bankName=doc.nextLine();
        int userId=doc.nextInt();
        doc.nextLine();
        String userName=doc.nextLine();
        long accountNumber=doc.nextLong();
        doc.nextLine();
        String accountType=doc.nextLine();
        double balance=doc.nextDouble();
        Bank b1=new Bank(bankName,userId,userName,accountNumber,
            accountType,balance); 
        b1.displayBankDetails();
        b1.displayUserDetails();
        b1.displayAccountDetails();
        String accountSummary=b1.createAccountSummary();
        System.out.println(accountSummary);
        boolean hasMinimumBalance=b1.hasMinimumBalance(1000);
        if (hasMinimumBalance) {
            System.out.println("Minimum balance is maintained");
        }
        else {
            System.out.println("Minimum balance is not maintained");
        }
        doc.close();   
    }
}