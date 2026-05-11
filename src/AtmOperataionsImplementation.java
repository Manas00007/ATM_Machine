import java.util.HashMap;
import java.util.Map;

public class AtmOperataionsImplementation implements AtmOperation {

    ATM atm=new ATM();
    Map<Double,String> miniStatement=new HashMap<>();

    @Override
    public void ViewBalance() {
        System.out.println("Available Balance: "+atm.getBalance());

    }

    @Override
    public void WithdrawAmaount(double withdrawAmount) {
        if(withdrawAmount<atm.getBalance()) {
            miniStatement.put(withdrawAmount,"Amount Withdrawn");
            System.out.println("Withdrawing Amount " + withdrawAmount + "succesfully");
            atm.setBalance(atm.getBalance() - withdrawAmount);
            ViewBalance();
        }
        else {
            System.out.println("INSUFFICIENT AMOUNT");
        }

    }
    @Override
    public void DepositAmaount(double depositAmount) {
        miniStatement.put(depositAmount,"Amount Deposited");
        System.out.println("Deposited Amount successfully: ");
        atm.setBalance(atm.getBalance()+depositAmount);
        ViewBalance();


    }

    @Override
    public void ViewStatement() {
        for(Map.Entry<Double,String> m:miniStatement.entrySet()) {
            System.out.println(m.getKey()+": "+m.getValue());
        }

    }

}
