import java.util.Scanner;
class ATM{

    private double balance=10000;
    private int pin=8979;
    static Scanner sc=new Scanner(System.in);

    public void cheakPin()
    {
        System.out.println("Enter your pin : ");
        int pin=sc.nextInt();

        if(pin==this.pin)
        {
            menu();
        }
        else{
            System.out.println("Invalid pin...");
            System.out.println("________________________________");
            cheakPin();
        }
    }
    public void menu()
    {
        System.out.println("1. cheak balance");
        System.out.println("2. withdraw");
        System.out.println("3. deposit");
        System.out.println("4. Exit");

        System.out.println("enter your choice :");
        int choice=sc.nextInt();

        switch(choice)
        {
            case 1:
                 cheakBalance() ;
                 break;
            case 2: 
                withdraw();
                break;
            case 3:
                deposit();
                break;
            case 4:
                System.out.println("Exit now...");
                break;
            default:
                System.out.println("Invalid option...");
        }
    }
    public void withdraw()
    {
        System.out.println("********* welcome to withdraw page ***********");
        System.out.println("enter withdraw amount : ");
        double amount=sc.nextDouble();
        if(amount<=balance)
        {
            balance=balance-amount;
            System.out.println("Money debited successfully...");
           try{
            Thread.sleep(5000);
           }catch(Exception e){}
            menu();
            
        }
    }
    public void deposit()
    {
        System.out.println("********* welcome to deposit page ***********");
        System.out.println("enter amount to deposit : ");
        double amount=sc.nextDouble();
        balance=balance+amount;
        System.out.println("Money added successfuly...");
        try{
            Thread.sleep(5000);
           }catch(Exception e){}
        menu();
    }

    public void cheakBalance()
    {
      System.out.println("********* welcome to cheak balance page ***********");
      System.out.println("balance is : "+balance);
      try{
            Thread.sleep(5000);
           }catch(Exception e){}

        menu();
    }
    


}

class ATMMain{
    public static void main(String[] args)
    {
        ATM a=new ATM();
        a.cheakPin();
    }
}