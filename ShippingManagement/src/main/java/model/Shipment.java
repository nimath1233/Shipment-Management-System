package model;

import java.util.Date;

public class Shipment {
    private int id;
    private String customerName;
    private String customerEmail;
    private String trackingNumber;
    private String packageDescription;
    private String status;
    private Date shippingDate;

    // Constructors
    public Shipment() {}

    public Shipment(String customerName, String customerEmail, String trackingNumber,
                    String packageDescription, String status, Date shippingDate) {
   
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.trackingNumber = trackingNumber;
        this.packageDescription = packageDescription;
        this.status = status;
        this.shippingDate = shippingDate;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public String getTrackingNumber() { return trackingNumber; }
    public void setTrackingNumber(String trackingNumber) { this.trackingNumber = trackingNumber; }

    public String getPackageDescription() { return packageDescription; }
    public void setPackageDescription(String packageDescription) { this.packageDescription = packageDescription; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Date getShippingDate() { return shippingDate; }
    public void setShippingDate(Date shippingDate) { this.shippingDate = shippingDate; }
}