import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AtmOperation op=new AtmOperataionsImplementation();
        ATM atm=new ATM();
        int atmNumber=12345;
        int atmPin=123;

        Scanner sc =new Scanner(System.in);
        System.out.println("==============WELCOME TO YOUR BALANCE===============");
        System.out.println("Enter ATM Number: ");
        int atmnumber=sc.nextInt();
        System.out.println("Enter ATM Pin: ");
        int atmpin=sc.nextInt();
        if((atmNumber==atmnumber) && (atmPin==atmpin)){
            System.out.println("validation Done");

            System.out.println("================CHOOSE OPERATION==============");
            System.out.println("1). VIEW AVAILABLE BALANCE");
            System.out.println("2). WITHDRAW AMOUNT");
            System.out.println("3). DEPOSIT AMOUNT");
            System.out.println("4). VIEW STATEMENT");
            System.out.println("0). EXIT");
            System.out.print("Enter choice: ");
            int choice=sc.nextInt();

            while(choice!=0) {

                while (choice != 0 || choice != 5) {

                switch (choice) {
                    case 1:
                        op.ViewBalance();
                        System.out.println("click -5- for menu");
                        choice=sc.nextInt();
                        break;
                    case 2:
                        System.out.println("Please enter the amount you would like to deposit");
                        int amount = sc.nextInt();
                        op.DepositAmaount(amount);
                        System.out.println("click -5- for menu");
                        choice=sc.nextInt();

                        break;

                    case 3:
                        System.out.println("Please enter the amount you would like to withdraw");
                        int amount1 = sc.nextInt();
                        if (amount1 <= atm.getBalance()) {
                            op.WithdrawAmaount(amount1);
                            break;
                        } else {
                            System.out.println("Insufficient balance");
                            break;

                        }

                    case 4:
                        op.ViewStatement();
                        break;

                    case 0:
                        System.out.println("Thank you for choosing our bank");
                        System.exit(0);

                }
            }
            }

        }
        else {
            System.out.println("invalid");
            System.exit(0);
        }

    }
}
