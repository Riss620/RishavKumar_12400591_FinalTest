package org.example;
import java.io.*;
import java.util.*;

class FileHandler {

    public static void loadCustomers(
            HashMap<Integer, Customer> customers)
            throws IOException {

        File file = new File("customers.txt");

        if (!file.exists()) {

            file.createNewFile();
            return;
        }

        BufferedReader br =
                new BufferedReader(
                        new FileReader(file));

        String line;

        while ((line = br.readLine()) != null) {

            String[] data = line.split(",");

            Customer customer =
                    new Customer(
                            Integer.parseInt(data[0]),
                            data[1],
                            data[2],
                            Integer.parseInt(data[3]),
                            Double.parseDouble(data[4]),
                            Double.parseDouble(data[5]),
                            Boolean.parseBoolean(data[6]));

            customers.put(
                    customer.getPersonId(),
                    customer);
        }

        br.close();
    }

    public static void saveCustomers(
            HashMap<Integer, Customer> customers)
            throws IOException {

        BufferedWriter bw =
                new BufferedWriter(
                        new FileWriter("customers.txt"));

        for (Customer c : customers.values()) {

            bw.write(
                    c.getPersonId() + "," +
                            c.getName() + "," +
                            c.getPhoneNumber() + "," +
                            c.getAccountNumber() + "," +
                            c.getBalance() + "," +
                            c.getSalary() + "," +
                            c.isLoanTaken());

            bw.newLine();
        }

        bw.close();
    }
    public static void loadLoans(
            ArrayList<Loan> loans)
            throws IOException {

        File file = new File("loans.txt");

        if (!file.exists()) {

            file.createNewFile();
            return;
        }

        BufferedReader br =
                new BufferedReader(
                        new FileReader(file));

        String line;

        while ((line = br.readLine()) != null) {

            String[] data = line.split(",");

            Loan loan =
                    new Loan(
                            data[0],
                            Integer.parseInt(data[1]),
                            data[2],
                            Double.parseDouble(data[3]),
                            Double.parseDouble(data[4]),
                            Integer.parseInt(data[5]));

            loans.add(loan);
        }

        br.close();
    }

    public static void saveLoans(
            ArrayList<Loan> loans)
            throws IOException {

        BufferedWriter bw =
                new BufferedWriter(
                        new FileWriter("loans.txt"));

        for (Loan loan : loans) {

            bw.write(
                    loan.getLoanId() + "," +
                            loan.getCustomerId() + "," +
                            loan.getLoanType() + "," +
                            loan.getPrincipalAmount() + "," +
                            loan.getRateOfInterest() + "," +
                            loan.getTimeInYears());

            bw.newLine();
        }

        bw.close();
    }
    public static void saveTransaction(
            String transaction)
            throws IOException {

        BufferedWriter bw =
                new BufferedWriter(
                        new FileWriter(
                                "transactions.txt",
                                true));

        bw.write(transaction);

        bw.newLine();

        bw.close();
    }
    public static void loadTransactions(
            LinkedList<String> transactions)
            throws IOException {

        File file =
                new File("transactions.txt");

        if (!file.exists()) {

            file.createNewFile();
            return;
        }

        BufferedReader br =
                new BufferedReader(
                        new FileReader(file));

        String line;

        while ((line = br.readLine()) != null) {

            transactions.add(line);
        }

        br.close();
    }
}