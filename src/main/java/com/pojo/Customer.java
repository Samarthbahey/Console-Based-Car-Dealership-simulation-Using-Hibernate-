package com.pojo;

import javax.persistence.*;

@Entity
@Table(name = "customer")
public class Customer {

    @Id
    @Column(name = "customer_id")
    private int customerid;

    @Column(name = "customer_name")
    private String customername;

    @Column(name = "customer_email")
    private String customeremail;

    @Column(name = "customer_address")
    private String customeraddress;

    @Column(name = "customer_contact")
    private long customercontactno;   // ✅ FIXED (int → long)

    // 💰 Payment details
    @Column(name = "payment_type")
    private String paymenttype;

    @Column(name = "payment_status")
    private String paymentstatus;

    @Column(name = "amount_paid")
    private int amountpaid;

    @Column(name = "amount_due")
    private int amountdue;

    // 🚗 Car booking / purchase details
    @Column(name = "car_name")
    private String carname;

    @Column(name = "car_brand")
    private String carbrand;

    @Column(name = "car_model")
    private String carmodel;

    @Column(name = "car_color")
    private String carcolor;

    @Column(name = "booking_status")
    private String bookingstatus;

    @Column(name = "booking_amount")
    private double bookingamount;

    @Column(name = "delivery_status")
    private String deliverystatus;

    // 🏢 Relationship
    @ManyToOne
    @JoinColumn(name = "dealership_name")  // FK
    private Core_Dealership dealership;

    // Default Constructor
    public Customer() {
        super();
    }

    // Parameterized Constructor
    public Customer(int customerid, String customername, String customeremail,
                    String customeraddress, long customercontactno,
                    String paymenttype, String paymentstatus,
                    int amountpaid, int amountdue,
                    String carname, String carbrand, String carmodel,
                    String carcolor, String bookingstatus,
                    double bookingamount, String deliverystatus) {

        this.customerid = customerid;
        this.customername = customername;
        this.customeremail = customeremail;
        this.customeraddress = customeraddress;
        this.customercontactno = customercontactno;
        this.paymenttype = paymenttype;
        this.paymentstatus = paymentstatus;
        this.amountpaid = amountpaid;
        this.amountdue = amountdue;
        this.carname = carname;
        this.carbrand = carbrand;
        this.carmodel = carmodel;
        this.carcolor = carcolor;
        this.bookingstatus = bookingstatus;
        this.bookingamount = bookingamount;
        this.deliverystatus = deliverystatus;
    }

    @Override
    public String toString() {
        return "Customer [customerid=" + customerid +
                ", customername=" + customername +
                ", carname=" + carname +
                ", carbrand=" + carbrand +
                ", carmodel=" + carmodel +
                ", carcolor=" + carcolor +
                ", bookingstatus=" + bookingstatus +
                ", bookingamount=" + bookingamount +
                ", deliverystatus=" + deliverystatus +
                ", paymenttype=" + paymenttype +
                ", paymentstatus=" + paymentstatus +
                ", amountpaid=" + amountpaid +
                ", amountdue=" + amountdue + "]";
    }

    // Getters & Setters

    public int getCustomerid() { return customerid; }
    public void setCustomerid(int customerid) { this.customerid = customerid; }

    public String getCustomername() { return customername; }
    public void setCustomername(String customername) { this.customername = customername; }

    public String getCustomeremail() { return customeremail; }
    public void setCustomeremail(String customeremail) { this.customeremail = customeremail; }

    public String getCustomeraddress() { return customeraddress; }
    public void setCustomeraddress(String customeraddress) { this.customeraddress = customeraddress; }

    public long getCustomercontactno() { return customercontactno; }
    public void setCustomercontactno(long customercontactno) { this.customercontactno = customercontactno; }

    public String getPaymenttype() { return paymenttype; }
    public void setPaymenttype(String paymenttype) { this.paymenttype = paymenttype; }

    public String getPaymentstatus() { return paymentstatus; }
    public void setPaymentstatus(String paymentstatus) { this.paymentstatus = paymentstatus; }

    public int getAmountpaid() { return amountpaid; }
    public void setAmountpaid(int amountpaid) { this.amountpaid = amountpaid; }

    public int getAmountdue() { return amountdue; }
    public void setAmountdue(int amountdue) { this.amountdue = amountdue; }

    public String getCarname() { return carname; }
    public void setCarname(String carname) { this.carname = carname; }

    public String getCarbrand() { return carbrand; }
    public void setCarbrand(String carbrand) { this.carbrand = carbrand; }

    public String getCarmodel() { return carmodel; }
    public void setCarmodel(String carmodel) { this.carmodel = carmodel; }

    public String getCarcolor() { return carcolor; }
    public void setCarcolor(String carcolor) { this.carcolor = carcolor; }

    public String getBookingstatus() { return bookingstatus; }
    public void setBookingstatus(String bookingstatus) { this.bookingstatus = bookingstatus; }

    public double getBookingamount() { return bookingamount; }
    public void setBookingamount(double bookingamount) { this.bookingamount = bookingamount; }

    public String getDeliverystatus() { return deliverystatus; }
    public void setDeliverystatus(String deliverystatus) { this.deliverystatus = deliverystatus; }

    public Core_Dealership getDealership() { return dealership; }
    public void setDealership(Core_Dealership dealership) { this.dealership = dealership; }
}