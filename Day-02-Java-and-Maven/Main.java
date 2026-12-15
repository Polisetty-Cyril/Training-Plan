record Customer(String name, int id) {
    Customer {   
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be greater than 0");
        }
    }
}

class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

class Account {
    private double balance;

    public Account(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        this.balance = initialBalance;
    }

    public void deposit(double amount) {            
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than 0");
        }
        balance += amount;                          
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than 0");
        }
        if (amount > balance) {                     
            throw new InsufficientFundsException(
                "Balance " + balance + " is less than requested " + amount);
        }
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }
}

class Main {
    public static void main(String[] args) {

        Customer c = new Customer("Asha", 1);
        System.out.println("Created: " + c);


        try {
            new Customer("   ", 2);
        } catch (IllegalArgumentException e) {
            System.out.println("Failed: " + e.getMessage());
        }

        Account account = new Account(1000);


        try {
            account.deposit(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("Failed: " + e.getMessage());
        }


        try {
            account.withdraw(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Failed: " + e.getMessage());
        }


        try {
            account.withdraw(5000);
        } catch (InsufficientFundsException e) {
            System.out.println("Failed: " + e.getMessage());
        }


        account.deposit(500);
        account.withdraw(200);
        System.out.println("Final balance: " + account.getBalance());
    }
}