package consoleRunner;
import java.util.*;


import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.bank.crudOperations.Service.CustomerService;
import dto.CustomerResponse;

@Component
public class ConsoleRunner implements CommandLineRunner {

    
    private CustomerService service;
    public ConsoleRunner(CustomerService service)
    {
    	this.service=service;
    }

    @Override
    public void run(String... args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("---- ATM LOGIN ----");
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        CustomerResponse user = null;

        try {
            user = service.login(name, pin);
            System.out.println("✅ Login Successful!");
        } catch (Exception e) {
            System.out.println("❌ Invalid Login!");
            sc.close();
            return;
        }

        while (true) {

            System.out.println("\n1. Check Balance\n2. Deposit\n3. Withdraw\n4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("💰 Balance: " +
                        service.checkBalance(user.getId()).getBalance());
                    break;

                case 2:
                    System.out.print("Enter Amount: ");
                    double d = sc.nextDouble();

                    System.out.println("✅ " +
                        service.deposit(user.getId(), d));
                    break;

                case 3:
                    System.out.print("Enter Amount: ");
                    double w = sc.nextDouble();

                    try {
                        System.out.println("✅ " +
                            service.withdraw(user.getId(), w));
                    } catch (Exception e) {
                        System.out.println("❌ " + e.getMessage());
                    }
                    break;
                
                case 4:
                    System.out.println("👋 Thank you!");
                    sc.close();
                    System.exit(0);
                    

                default:
                    System.out.println("❌ Invalid Choice!");
            }
        }
    }
}