package com.example.toolrentalapp01;

public class Payment {
    private String amount, method, reference, date;

    public Payment(String amount, String method, String reference, String date) {
        this.amount = amount;
        this.method = method;
        this.reference = reference;
        this.date = date;
    }

    public String getAmount() { return amount; }
    public String getMethod() { return method; }
    public String getReference() { return reference; }
    public String getDate() { return date; }
}
