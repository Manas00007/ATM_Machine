import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AtmOperation op=new AtmOperataionsImplementation();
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
            System.out.println("5). EXIT");
            System.out.print("Enter choice: ");
            int choice=sc.nextInt();

            while(choice>=1 && choice<5){
                switch(choice){
                    case 1:



                }
            }

        }
        else {
            System.out.println("invalid");
            System.exit(0);
        }

    }
}
