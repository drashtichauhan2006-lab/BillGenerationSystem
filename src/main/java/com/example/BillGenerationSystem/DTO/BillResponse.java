package com.example.BillGenerationSystem.DTO;

public class BillResponse {

    private String cName;
    private String pName;
    private double price;
    private int quantity;
    private double baseAmount;
    private int gst;
    private double gstAmount;
    private double totalAmount;

    public BillResponse() {
    }

    public BillResponse(String cName, String pName, double price, int quantity,
                        double baseAmount, int gst, double gstAmount, double totalAmount) {
        this.cName = cName;
        this.pName = pName;
        this.price = price;
        this.quantity = quantity;
        this.baseAmount = baseAmount;
        this.gst = gst;
        this.gstAmount = gstAmount;
        this.totalAmount = totalAmount;
    }

    public String getcName() {
        return cName;
    }

    public String getpName() {
        return pName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getBaseAmount() {
        return baseAmount;
    }

    public int getGst() {
        return gst;
    }

    public double getGstAmount() {
        return gstAmount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}
