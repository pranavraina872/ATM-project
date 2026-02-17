package atm;

public class ATMOperations {
    ATM atm=new ATM();
    public Double viewBalance() {
//        System.out.println("The Balance is "+atm.getBalance());
        if(atm.getBalance()==null){

            atm.setBalance(Double.valueOf(0));
        }
        System.out.println("The Balance is "+atm.getBalance());
        return atm.getBalance();

    }
    public void deposit(Double amount){
        if(atm.getBalance()==null){
            atm.setBalance(Double.valueOf(0));
        }
        atm.setBalance(atm.getBalance()+amount);
        viewBalance();
    }
    public  void withdraw(Double amount){
        if(atm.getBalance()==null){
            atm.setBalance(Double.valueOf(0));
        }
        atm.setBalance(atm.getBalance()-amount);
        viewBalance();;
    }

}
