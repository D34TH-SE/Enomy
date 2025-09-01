package com.phonyt.model;

public class Conversion {
    private double amount;
    private String fromCurrency;
    private String toCurrency;
    private double convertedAmount;

    public Conversion(double amount, String fromCurrency, String toCurrency, double convertedAmount) {
        this.amount = amount;
        this.fromCurrency = fromCurrency;
        this.toCurrency = toCurrency;
        this.convertedAmount = convertedAmount;
    }

    public double getAmount() { return amount; }
    public String getFromCurrency() { return fromCurrency; }
    public String getToCurrency() { return toCurrency; }
    public double getConvertedAmount() { return convertedAmount; }
}
