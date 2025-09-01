package com.phonyt.model;

public class InvestmentQuote {
    private double lumpSum;
    private double monthly;
    private String planType;

    // Results for 1 year
    private double minYear1, maxYear1, profitYear1, feesYear1, taxesYear1;

    // Results for 5 years
    private double minYear5, maxYear5, profitYear5, feesYear5, taxesYear5;

    // Results for 10 years
    private double minYear10, maxYear10, profitYear10, feesYear10, taxesYear10;

    public InvestmentQuote() {
        // Default constructor for Spring MVC and DAO
    }

    public InvestmentQuote(double lumpSum, double monthly, String planType) {
        this.lumpSum = lumpSum;
        this.monthly = monthly;
        this.planType = planType;
    }

    // Getters and Setters for Input Fields

    public double getLumpSum() {
        return lumpSum;
    }

    public void setLumpSum(double lumpSum) {
        this.lumpSum = lumpSum;
    }

    public double getMonthly() {
        return monthly;
    }

    public void setMonthly(double monthly) {
        this.monthly = monthly;
    }

    public String getPlanType() {
        return planType;
    }

    public void setPlanType(String planType) {
        this.planType = planType;
    }


    public double getMinYear1() {
        return minYear1;
    }

    public void setMinYear1(double minYear1) {
        this.minYear1 = minYear1;
    }

    public double getMaxYear1() {
        return maxYear1;
    }

    public void setMaxYear1(double maxYear1) {
        this.maxYear1 = maxYear1;
    }

    public double getProfitYear1() {
        return profitYear1;
    }

    public void setProfitYear1(double profitYear1) {
        this.profitYear1 = profitYear1;
    }

    public double getFeesYear1() {
        return feesYear1;
    }

    public void setFeesYear1(double feesYear1) {
        this.feesYear1 = feesYear1;
    }

    public double getTaxesYear1() {
        return taxesYear1;
    }

    public void setTaxesYear1(double taxesYear1) {
        this.taxesYear1 = taxesYear1;
    }


    public double getMinYear5() {
        return minYear5;
    }

    public void setMinYear5(double minYear5) {
        this.minYear5 = minYear5;
    }

    public double getMaxYear5() {
        return maxYear5;
    }

    public void setMaxYear5(double maxYear5) {
        this.maxYear5 = maxYear5;
    }

    public double getProfitYear5() {
        return profitYear5;
    }

    public void setProfitYear5(double profitYear5) {
        this.profitYear5 = profitYear5;
    }

    public double getFeesYear5() {
        return feesYear5;
    }

    public void setFeesYear5(double feesYear5) {
        this.feesYear5 = feesYear5;
    }

    public double getTaxesYear5() {
        return taxesYear5;
    }

    public void setTaxesYear5(double taxesYear5) {
        this.taxesYear5 = taxesYear5;
    }


    public double getMinYear10() {
        return minYear10;
    }

    public void setMinYear10(double minYear10) {
        this.minYear10 = minYear10;
    }

    public double getMaxYear10() {
        return maxYear10;
    }

    public void setMaxYear10(double maxYear10) {
        this.maxYear10 = maxYear10;
    }

    public double getProfitYear10() {
        return profitYear10;
    }

    public void setProfitYear10(double profitYear10) {
        this.profitYear10 = profitYear10;
    }

    public double getFeesYear10() {
        return feesYear10;
    }

    public void setFeesYear10(double feesYear10) {
        this.feesYear10 = feesYear10;
    }

    public double getTaxesYear10() {
        return taxesYear10;
    }

    public void setTaxesYear10(double taxesYear10) {
        this.taxesYear10 = taxesYear10;
    }
}
