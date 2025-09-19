import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        AccountTest();

    }
    public static  void AccountTest(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Account Holder's Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Account Number: ");
        int Acnum = sc.nextInt();
        System.out.print("Enter Initial Balance: ");
        double bal =sc.nextDouble();
        System.out.print("Enter the Account Type: ");
        String Actype = sc.next();
        System.out.println("Creating "+ name +" Account");

        Bank created = new Bank(name,Acnum,Actype,bal);
        
        System.out.println("To Withdraw Money          :Press 1");
        System.out.println("To Deposit Money           :Press 2");
        System.out.println("To Check Balance           :Press 3");
        System.out.println("To View Account Details    :Press 4");
        System.out.println("To Exit                    :Press 5");
        int option = sc.nextInt();
        
        switch (option) {
            case 1 :
                System.out.print("Enter the withdraw Amount: ");
                double wit = sc.nextDouble();
                System.out.print("Current Balance: ");
                created.withdrawMoney(wit);
                break;
            case 2 :
                System.out.print("Enter the deposit Amount: ");
                double dep = sc.nextDouble();
                System.out.print("Current Balance ");
                created.depositMoney(dep);
                break;
            case 3 :
                System.out.println("Current Balance: "+created.getCurBal());
                break;
            case 4 :
                System.out.println("Account Holder: " + created.getAcHolder());
                System.out.println("Account Number: "+ created.getAcNum());
                System.out.println("Account type: "+ created.getAcType());
                break;
            case 5 :
                break;
            default:
                System.out.println("Wena ewaa click karanna epaa");
                sc.close();
        }
    
    }
   
    
}
