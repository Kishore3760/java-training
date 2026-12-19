
class BankAccount {

    private long accNo;
    private String accHolder;
    private double balance;

    // Parameterized constructor
    BankAccount(long accNo, String accHolder, double balance) {
        this.accNo = accNo;
        this.accHolder = accHolder;
        this.balance = Math.max(0, balance);
    }

    // Setters
    public void setAccNo(long accNo) {
        this.accNo = accNo;
    }

    public void setAccHolder(String accHolder) {
        this.accHolder = accHolder;
    }

    // Getters
    public long getAccNo() {
        return accNo;
    }

    public String getAccHolder() {
        return accHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Amount withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount");
        }
    }

    // Display details
    void displayDetails() {
        System.out.println("Account Number: " + getAccNo());
        System.out.println("Account Holder: " + getAccHolder());
        System.out.println("Balance: " + getBalance());
    }

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount(123456, "Arun", 5000);

        b1.displayDetails();

        b1.deposit(2000);

        b1.withdraw(1000);

        b1.withdraw(10000);

        System.out.println("Final Balance: " + b1.getBalance());
    }
}

