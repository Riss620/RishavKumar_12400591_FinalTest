package org.example;

import java.util.*;

class ReportService {

    public static void generateReport(
            HashMap<Integer, Customer> customers,
            ArrayList<Loan> loans) {

        System.out.println("\n========== BANK REPORT ==========");

        System.out.println(
                "Total Customers : "
                        + customers.size());

        double totalLoans = 0;
        double highestLoan = 0;
        double interestGenerated = 0;

        int customerId = -1;

        for (Loan loan : loans) {

            totalLoans +=
                    loan.getPrincipalAmount();

            interestGenerated +=
                    loan.calculateCompoundInterest();

            if (loan.getPrincipalAmount()
                    > highestLoan) {

                highestLoan =
                        loan.getPrincipalAmount();

                customerId =
                        loan.getCustomerId();
            }
        }

        double totalBalance = 0;

        for (Customer customer :
                customers.values()) {

            totalBalance +=
                    customer.getBalance();
        }

        System.out.println(
                "Total Loans Issued : ₹"
                        + totalLoans);

        System.out.println(
                "Highest Loan Amount : ₹"
                        + highestLoan);

        System.out.println(
                "Total Bank Balance : ₹"
                        + totalBalance);

        System.out.println(
                "Interest Generated : ₹"
                        + interestGenerated);

        if (customers.containsKey(customerId)) {

            System.out.println(
                    "Customer With Highest Loan : "
                            + customers.get(customerId)
                            .getName());
        }
    }
}