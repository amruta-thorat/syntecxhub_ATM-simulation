import java.util.*;

public class atm_simulation {

    // Account Class
    static class Account {
        String username;
        int pin;
        double balance;

        Account(String username, int pin) {
            this.username = username;
            this.pin = pin;
            this.balance = 0;
        }

        void deposit(double amount) {
            balance += amount;
            System.out.println("Amount deposited successfully.");
        }

        void withdraw(double amount) {
            if (balance >= amount) {
                balance -= amount;
                System.out.println("Withdrawal successful.");
            } else {
                System.out.println("Insufficient balance.");
            }
        }

        void showBalance() {
            System.out.println("Current Balance: " + balance);
        }
    }

    // ATM Class
    static class Atm {
        ArrayList<Account> accounts = new ArrayList<>();

        void addAccount(Account ac) {
            accounts.add(ac);
        }

        void removeAccount(String username) {
            for (int i = 0; i < accounts.size(); i++) {
                if (accounts.get(i).username.equals(username)) {
                    accounts.remove(i);
                    System.out.println("Account removed successfully.");
                    return;
                }
            }
            System.out.println("Account not found!");
        }

        boolean validatePin(String username, int pin) {
            for (Account ac : accounts) {
                if (ac.username.equals(username) && ac.pin == pin) {
                    return true;
                }
            }
            return false;
        }

        Account getAccount(String username) {
            for (Account ac : accounts) {
                if (ac.username.equals(username)) {
                    return ac;
                }
            }
            return null;
        }
    }

    // Main Method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Atm atm = new Atm();
        int choice;

        do {
            System.out.println("\n--- ATM Simulation ---");
            System.out.println("1. Add Account");
            System.out.println("2. Remove Account");
            System.out.println("3. Use ATM");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter username: ");
                    String username = sc.next();

                    System.out.print("Enter PIN: ");
                    int pin = sc.nextInt();

                    atm.addAccount(new Account(username, pin));
                    System.out.println("Account created successfully.");
                    break;

                case 2:
                    System.out.print("Enter username to remove: ");
                    String removeUser = sc.next();

                    atm.removeAccount(removeUser);
                    break;

                case 3:
                    System.out.print("Enter username: ");
                    String loginUser = sc.next();

                    System.out.print("Enter PIN: ");
                    int loginPin = sc.nextInt();

                    if (atm.validatePin(loginUser, loginPin)) {

                        System.out.println("Login successful!");

                        Account currentUser = atm.getAccount(loginUser);

                        int atmChoice;

                        do {
                            System.out.println("\n--- ATM Menu ---");
                            System.out.println("1. Deposit");
                            System.out.println("2. Withdraw");
                            System.out.println("3. Check Balance");
                            System.out.println("4. Logout");
                            System.out.print("Enter choice: ");

                            atmChoice = sc.nextInt();

                            switch (atmChoice) {

                                case 1:
                                    System.out.print("Enter amount to deposit: ");
                                    double deposit = sc.nextDouble();
                                    currentUser.deposit(deposit);
                                    break;

                                case 2:
                                    System.out.print("Enter amount to withdraw: ");
                                    double withdraw = sc.nextDouble();
                                    currentUser.withdraw(withdraw);
                                    break;

                                case 3:
                                    currentUser.showBalance();
                                    break;

                                case 4:
                                    System.out.println("Logged out successfully.");
                                    break;

                                default:
                                    System.out.println("Invalid choice.");
                            }

                        } while (atmChoice != 4);

                    } else {
                        System.out.println("Invalid username or PIN.");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using ATM!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}