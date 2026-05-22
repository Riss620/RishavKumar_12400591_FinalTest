package org.example;
import java.util.*;
import java.io.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static HashMap<Integer, Customer> customers =
            new HashMap<>();

    static ArrayList<Loan> loans =
            new ArrayList<>();

    static LinkedList<String> transactions =
            new LinkedList<>();

    static TreeMap<Integer, Double> loanReports =
            new TreeMap<>();

    static BankAccount account =
            new BankAccount();

    static int totalCustomers = 0;

    public static void main(String[] args) {

        try {

            System.out.println(
                    "Loading customer records...");
            FileHandler.loadCustomers(customers);

            System.out.println(
                    "Loading loan records...");
            FileHandler.loadLoans(loans);

            System.out.println(
                    "Loading transactions...");
            FileHandler.loadTransactions(transactions);

            System.out.println(
                    "Data Loaded Successfully.");

        } catch (IOException e) {

            System.out.println(
                    "File Loading Error.");
        }

        while (true) {

            System.out.println(
                    "\n===== FinNova Bank =====");

            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Create Loan");
            System.out.println("4. Calculate Simple Interest");
            System.out.println("5. Calculate Compound Interest");
            System.out.println("6. Deposit Money");
            System.out.println("7. Withdraw Money");
            System.out.println("8. View Transactions");
            System.out.println("9. Generate Reports");
            System.out.println("10. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addCustomer();
                    break;

                case 2:
                    viewCustomers();
                    break;

                case 3:
                    createLoan();
                    break;

                case 4:
                    calculateSI();
                    break;

                case 5:
                    calculateCI();
                    break;

                case 6:
                    depositMoney();
                    break;

                case 7:
                    withdrawMoney();
                    break;

                case 8:
                    viewTransactions();
                    break;

                case 9:
                    ReportService.generateReport(
                            customers, loans);
                    break;

                case 10:
                    exitSystem();
                    break;

                default:
                    System.out.println(
                            "Invalid Choice.");
            }
        }
    }

    static void addCustomer() {

        try {

            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Phone Number: ");
            String phone = sc.nextLine();

            System.out.print("Enter Account Number: ");
            int accountNo = sc.nextInt();

            System.out.print("Enter Initial Balance: ");
            double balance = sc.nextDouble();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();

            Customer customer =
                    new Customer(
                            id,
                            name,
                            phone,
                            accountNo,
                            balance,
                            salary,
                            false);

            customers.put(id, customer);

            totalCustomers++;

            System.out.println(
                    "Customer Added Successfully.");

        } catch (Exception e) {

            System.out.println(
                    "Invalid Input.");
        }
    }

    static void viewCustomers() {

        if (customers.isEmpty()) {

            System.out.println(
                    "No Customers Found.");
            return;
        }

        for (Customer customer :
                customers.values()) {

            customer.displayDetails();
        }
    }

    static void createLoan() {

        try {

            System.out.print("Enter Customer ID: ");

            int customerId = sc.nextInt();

            Customer customer =
                    customers.get(customerId);

            if (customer == null) {

                System.out.println(
                        "Customer Not Found.");
                return;
            }

            sc.nextLine();

            System.out.print("Enter Loan ID: ");
            String loanId = sc.nextLine();

            System.out.print("Enter Loan Type: ");
            String loanType = sc.nextLine();

            System.out.print("Enter Principal Amount: ");
            double principal = sc.nextDouble();

            System.out.print("Enter Rate Of Interest: ");
            double rate = sc.nextDouble();

            System.out.print("Enter Time (Years): ");
            int time = sc.nextInt();

            double eligibleLoan;

            if (customer.getSalary() < 25000) {

                eligibleLoan = 200000;
            }

            else if (customer.getSalary() <= 50000) {

                eligibleLoan = 500000;
            }

            else {

                eligibleLoan = 1000000;
            }

            if (principal > eligibleLoan) {

                throw new InvalidLoanException(
                        "Loan exceeds eligibility.");
            }

            Loan loan =
                    new Loan(
                            loanId,
                            customerId,
                            loanType,
                            principal,
                            rate,
                            time);

            loans.add(loan);

            customer.setLoanTaken(true);

            transactions.add(
                    "Loan Created For Customer "
                            + customerId +
                            " Amount ₹" +
                            principal);

            FileHandler.saveTransaction(
                    "Loan Created For Customer "
                            + customerId +
                            " Amount ₹" +
                            principal);

            System.out.println(
                    "Loan Created Successfully.");

        } catch (InvalidLoanException e) {

            System.out.println(
                    "ERROR: " + e.getMessage());

        } catch (Exception e) {

            System.out.println(
                    "Invalid Input.");
        }
    }

    static void calculateSI() {

        try {

            System.out.print("Enter Principal: ");

            double p = sc.nextDouble();

            System.out.print("Enter Rate: ");

            double r = sc.nextDouble();

            System.out.print("Enter Time: ");

            double t = sc.nextDouble();

            double si =
                    (p * r * t) / 100;

            System.out.println(
                    "Simple Interest = ₹" + si);

            System.out.println(
                    "Total Amount = ₹" + (p + si));

        } catch (Exception e) {

            System.out.println(
                    "Calculation Error.");
        }
    }

    static void calculateCI() {

        try {

            System.out.print("Enter Principal: ");

            double p = sc.nextDouble();

            System.out.print("Enter Rate: ");

            double r = sc.nextDouble();

            System.out.print("Enter Time: ");

            double t = sc.nextDouble();

            double amount =
                    p * Math.pow((1 + r / 100), t);

            double ci = amount - p;

            System.out.println(
                    "Compound Interest = ₹" + ci);

            System.out.println(
                    "Total Amount = ₹" + amount);

        } catch (Exception e) {

            System.out.println(
                    "Calculation Error.");
        }
    }

    static void depositMoney() {

        try {

            System.out.print(
                    "Enter Customer ID: ");

            int id = sc.nextInt();

            Customer customer =
                    customers.get(id);

            if (customer == null) {

                System.out.println(
                        "Customer Not Found.");
                return;
            }

            System.out.print(
                    "Enter Deposit Amount: ");

            double amount = sc.nextDouble();

            account.deposit(customer, amount);

            String transaction =
                    "Account "
                            + customer.getAccountNumber()
                            + " Deposited ₹"
                            + amount;

            transactions.add(transaction);

            FileHandler.saveTransaction(transaction);

            System.out.println(
                    "Updated Balance = ₹"
                            + customer.getBalance());

        } catch (InvalidAmountException e) {

            System.out.println(
                    "ERROR: " + e.getMessage());

        } catch (Exception e) {

            System.out.println(
                    "Transaction Error.");
        }
    }

    static void withdrawMoney() {

        try {

            System.out.print(
                    "Enter Customer ID: ");

            int id = sc.nextInt();

            Customer customer =
                    customers.get(id);

            if (customer == null) {

                System.out.println(
                        "Customer Not Found.");
                return;
            }

            System.out.print(
                    "Enter Withdraw Amount: ");

            double amount = sc.nextDouble();

            account.withdraw(customer, amount);

            String transaction =
                    "Account "
                            + customer.getAccountNumber()
                            + " Withdrawn ₹"
                            + amount;

            transactions.add(transaction);

            FileHandler.saveTransaction(transaction);

            System.out.println(
                    "Remaining Balance = ₹"
                            + customer.getBalance());

        } catch (InvalidAmountException |
                 InsufficientBalanceException e) {

            System.out.println(
                    "ERROR: " + e.getMessage());

        } catch (Exception e) {

            System.out.println(
                    "Transaction Error.");
        }
    }

    static void viewTransactions() {

        if (transactions.isEmpty()) {

            System.out.println(
                    "No Transactions Found.");
            return;
        }

        System.out.println(
                "\n===== TRANSACTION HISTORY =====");

        for (String transaction :
                transactions) {

            System.out.println(transaction);
        }
    }
    static void exitSystem() {

        try {

            System.out.println(
                    "Saving customer data...");

            FileHandler.saveCustomers(customers);

            System.out.println(
                    "Saving loan data...");

            FileHandler.saveLoans(loans);

            System.out.println(
                    "Data Saved Successfully.");

        } catch (IOException e) {

            System.out.println(
                    "Saving Error.");
        }

        System.out.println(
                "Thank You For Using FinNova Bank");

        System.exit(0);
    }
}