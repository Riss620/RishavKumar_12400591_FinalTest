package org.example;

class Loan {

    private String loanId;
    private int customerId;
    private String loanType;
    private double principalAmount;
    private double rateOfInterest;
    private int timeInYears;

    public Loan(String loanId,
                int customerId,
                String loanType,
                double principalAmount,
                double rateOfInterest,
                int timeInYears) {

        this.loanId = loanId;
        this.customerId = customerId;
        this.loanType = loanType;
        this.principalAmount = principalAmount;
        this.rateOfInterest = rateOfInterest;
        this.timeInYears = timeInYears;
    }

    public double calculateSimpleInterest() {

        return (principalAmount *
                rateOfInterest *
                timeInYears) / 100;
    }

    public double calculateCompoundInterest() {

        double amount = principalAmount *
                Math.pow((1 + rateOfInterest / 100),
                        timeInYears);

        return amount - principalAmount;
    }

    public String getLoanId() {
        return loanId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getLoanType() {
        return loanType;
    }

    public double getPrincipalAmount() {
        return principalAmount;
    }

    public double getRateOfInterest() {
        return rateOfInterest;
    }

    public int getTimeInYears() {
        return timeInYears;
    }
}