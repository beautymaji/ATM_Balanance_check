import java.util.*;

public class ATMSystem {

    // --- Account Class ---
    static class Account {
        private final String accNumber;
        private final String pin;
        private double balance;
        private final List<String> transactions;

        public Account(String accNumber, String pin, double balance) {
            this.accNumber = accNumber;
            this.pin = pin;
            this.balance = balance;
            this.transactions = new ArrayList<>();
            transactions.add("Account created with balance: " + balance);
        }

        public boolean validate(String enteredAcc, String enteredPin) {
            return accNumber.equals(enteredAcc) && pin.equals(enteredPin);
        }

        public double getBalance() {
            return balance;
        }

        public void deposit(double amount) {
            balance += amount;
            transactions.add("Deposited: " + amount + ", New balance: " + balance);
        }

        public boolean withdraw(double amount) {
            if (amount <= balance) {
                balance -= amount;
                transactions.add("Withdrew: " + amount + ", New balance: " + balance);
                return true;
            } else {
                transactions.add("Failed withdrawal attempt: " + amount + " (Insufficient funds)");
                return false;
            }
        }

        public List<String> getTransactions() {
            return new ArrayList<>(transactions); // Return a copy to protect data
        }
    }

    // --- ATM Class ---
    static class ATM {
        private final Map<String, Account> accounts;
        private final Scanner scanner;

        public ATM(Map<String, Account> accounts) {
            this.accounts = accounts;
            this.scanner = new Scanner(System.in);
        }

        public void start() {
            System.out.println("=== Welcome to Simple ATM ===");
            System.out.print("Enter Account Number: ");
            String acc = scanner.nextLine().trim();

            System.out.print("Enter PIN: ");
            String pin = scanner.nextLine().trim();

            Account account = accounts.get(acc);

            if (account == null || !account.validate(acc, pin)) {
                System.out.println("Invalid credentials. Exiting.");
                return;
            }

            boolean exit = false;
            while (!exit) {
                System.out.println("\n----- ATM Menu -----");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Transaction History");
                System.out.println("5. Exit");
                System.out.print("Choose an option: ");

                int choice = readInt();
switch (choice) {
    case 1 -> System.out.printf("Current Balance: %.2f%n", account.getBalance());
    case 2 -> {
        System.out.print("Enter deposit amount: ");
        double dep = readAmount();
        if (dep <= 0) {
            System.out.println("Invalid amount. Please try again.");
        } else {
            account.deposit(dep);
            System.out.println("Deposit successful.");
        }
    }
    case 3 -> {
        System.out.print("Enter withdrawal amount: ");
        double w = readAmount();
        if (w <= 0) {
            System.out.println("Invalid amount. Please try again.");
        } else if (account.withdraw(w)) {
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Insufficient funds.");
        }
    }
    case 4 -> {
        System.out.println("---- Transaction History ----");
        for (String t : account.getTransactions()) {
            System.out.println(t);
        }
    }
    case 5 -> {
        System.out.println("Thank you  ");
        exit = true;
    }
    default -> System.out.println("Invalid option. Please try again.");
}

            }
        }

        private double readAmount() {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                return -1;
            }
        }

        private int readInt() {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                return -1;
            }
        }
    }

    // --- Main Method ---
    public static void main(String[] args) {
        Map<String, Account> accounts = new HashMap<>();

        // Predefined sample accounts
        accounts.put("12345", new Account("12345", "6789", 1000.0));
        accounts.put("54321", new Account("54321", "9876", 500.0));

        ATM atm = new ATM(accounts);
        atm.start();
    }
}