package org.example;
class Customer extends Person {

    private final int accountNumber;
    private double balance;
    private boolean loanTaken;
    private double salary;

    public Customer(int personId, String name, String phoneNumber,
                    int accountNumber, double balance,
                    double salary, boolean loanTaken) {

        super(personId, name, phoneNumber);

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.salary = salary;
        this.loanTaken = loanTaken;
    }


    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public boolean isLoanTaken() {
        return loanTaken;
    }

    public void setLoanTaken(boolean loanTaken) {
        this.loanTaken = loanTaken;
    }

    public double getSalary() {
        return salary;
    }

    public int getPersonId() {
        return personId;
    }

    public String getName() {
        return name;
    }

    @Override
    public void displayDetails() {

        System.out.println("--------------------------------");
        System.out.println("Customer ID : " + personId);
        System.out.println("Name        : " + name);
        System.out.println("Phone       : " + phoneNumber);
        System.out.println("Account No  : " + accountNumber);
        System.out.println("Balance     : ₹" + balance);
        System.out.println("Salary      : ₹" + salary);
        System.out.println("Loan Taken  : " + loanTaken);
    }
}