package com.example.toolrentalapp01;

public class Order {
    private String toolName;
    private String userName;
    private String rentalDate;
    private String returnDate;

    public Order(String toolName, String userName, String rentalDate, String returnDate) {
        this.toolName = toolName;
        this.userName = userName;
        this.rentalDate = rentalDate;
        this.returnDate = returnDate;
    }

    public String getToolName() {
        return toolName;
    }

    public String getUserName() {
        return userName;
    }

    public String getRentalDate() {
        return rentalDate;
    }

    public String getReturnDate() {
        return returnDate;
    }
}
