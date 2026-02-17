package atm;

import java.util.Scanner;

public class MainATM {
    public static void main(String[] args) {
        ATMOperations atmOperations = new ATMOperations();
         String pin ="1234";
        Scanner sc = new Scanner(System.in);
        System.out.println("enter pin");
            String pincode= sc.nextLine();
        if (pincode.equals(pin)) {
            while (true) {
                System.out.println("The ATM is provide the below operation");
                System.out.println("1.ViewBalance\n2 Deposit\n3 withdraw\n4 Break");
                System.out.println("enter the operation");
                String operation = sc.nextLine();
                if (operation.contains("1")) {
                    atmOperations.viewBalance();

                } else if (operation.contains("2")) {
                    System.out.println("Enter the amount to Deposit");
                    Double amount = sc.nextDouble();
                    atmOperations.deposit(amount);
                } else if (operation.contains("3")) {
                    System.out.println("enter the amount to withdraw");
                    Double amount = sc.nextDouble();
                    atmOperations.withdraw(amount);



                }

            }
        }else {
            System.out.println("pincode not match");


        }
        }
    }

