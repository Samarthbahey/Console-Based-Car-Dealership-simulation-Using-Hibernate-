package com.pojo;

import javax.persistence.*;

@Entity
@Table(name = "supplier")
public class Supplier {

    @Id
    @Column(name = "supplier_company_name")
    private String suppliercompanyname;

    @Column(name = "supplier_name")
    private String suppliername;

    @Column(name = "supplier_email")
    private String supplieremail;

    @Column(name = "supplier_contact")
    private String suppliercontact;

    @Column(name = "supplier_address")
    private String supplieraddress;

    // 📦 Supply details
    @Column(name = "product_name")
    private String productname;

    @Column(name = "supply_category")
    private String supplycategory;

    @Column(name = "quantity_supplied")
    private int quantitysupplied;

    @Column(name = "supply_date")
    private String supplydate;

    @Column(name = "supply_status")
    private String supplystatus;

    // 💰 Billing details
    @Column(name = "bill_amount")
    private double billamount;

    @Column(name = "gst_amount")
    private double gstamount;

    @Column(name = "payment_mode")
    private String paymentmode;

    @Column(name = "payment_status")
    private String paymentstatus;

    @Column(name = "amount_paid")
    private double amountpaid;

    @Column(name = "amount_pending")
    private double amountpending;

    @Column(name = "payment_due_date")
    private String paymentduedate;

    @Column(name = "invoice_no")
    private String invoiceno;

    @Column(name = "rating")
    private int rating;

    // 🏢 Relationship
    @ManyToOne
    @JoinColumn(name = "dealership_name")
    private Core_Dealership dealership;

    // Default Constructor
    public Supplier() {
        super();
    }

    // Parameterized Constructor
    public Supplier(String suppliercompanyname, String suppliername, String supplieremail,
                    String suppliercontact, String supplieraddress,
                    String productname, String supplycategory,
                    int quantitysupplied, String supplydate, String supplystatus,
                    double billamount, double gstamount,
                    String paymentmode, String paymentstatus,
                    double amountpaid, double amountpending,
                    String paymentduedate, String invoiceno, int rating) {

        this.suppliercompanyname = suppliercompanyname;
        this.suppliername = suppliername;
        this.supplieremail = supplieremail;
        this.suppliercontact = suppliercontact;
        this.supplieraddress = supplieraddress;
        this.productname = productname;
        this.supplycategory = supplycategory;
        this.quantitysupplied = quantitysupplied;
        this.supplydate = supplydate;
        this.supplystatus = supplystatus;
        this.billamount = billamount;
        this.gstamount = gstamount;
        this.paymentmode = paymentmode;
        this.paymentstatus = paymentstatus;
        this.amountpaid = amountpaid;
        this.amountpending = amountpending;
        this.paymentduedate = paymentduedate;
        this.invoiceno = invoiceno;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Supplier [suppliercompanyname=" + suppliercompanyname +
                ", suppliername=" + suppliername +
                ", productname=" + productname +
                ", supplycategory=" + supplycategory +
                ", quantitysupplied=" + quantitysupplied +
                ", supplystatus=" + supplystatus +
                ", billamount=" + billamount +
                ", gstamount=" + gstamount +
                ", paymentstatus=" + paymentstatus +
                ", amountpaid=" + amountpaid +
                ", amountpending=" + amountpending +
                ", invoiceno=" + invoiceno +
                ", rating=" + rating + "]";
    }

    // Getters & Setters

    public String getSuppliercompanyname() { return suppliercompanyname; }
    public void setSuppliercompanyname(String suppliercompanyname) { this.suppliercompanyname = suppliercompanyname; }

    public String getSuppliername() { return suppliername; }
    public void setSuppliername(String suppliername) { this.suppliername = suppliername; }

    public String getSupplieremail() { return supplieremail; }
    public void setSupplieremail(String supplieremail) { this.supplieremail = supplieremail; }

    public String getSuppliercontact() { return suppliercontact; }
    public void setSuppliercontact(String suppliercontact) { this.suppliercontact = suppliercontact; }

    public String getSupplieraddress() { return supplieraddress; }
    public void setSupplieraddress(String supplieraddress) { this.supplieraddress = supplieraddress; }

    public String getProductname() { return productname; }
    public void setProductname(String productname) { this.productname = productname; }

    public String getSupplycategory() { return supplycategory; }
    public void setSupplycategory(String supplycategory) { this.supplycategory = supplycategory; }

    public int getQuantitysupplied() { return quantitysupplied; }
    public void setQuantitysupplied(int quantitysupplied) { this.quantitysupplied = quantitysupplied; }

    public String getSupplydate() { return supplydate; }
    public void setSupplydate(String supplydate) { this.supplydate = supplydate; }

    public String getSupplystatus() { return supplystatus; }
    public void setSupplystatus(String supplystatus) { this.supplystatus = supplystatus; }

    public double getBillamount() { return billamount; }
    public void setBillamount(double billamount) { this.billamount = billamount; }

    public double getGstamount() { return gstamount; }
    public void setGstamount(double gstamount) { this.gstamount = gstamount; }

    public String getPaymentmode() { return paymentmode; }
    public void setPaymentmode(String paymentmode) { this.paymentmode = paymentmode; }

    public String getPaymentstatus() { return paymentstatus; }
    public void setPaymentstatus(String paymentstatus) { this.paymentstatus = paymentstatus; }

    public double getAmountpaid() { return amountpaid; }
    public void setAmountpaid(double amountpaid) { this.amountpaid = amountpaid; }

    public double getAmountpending() { return amountpending; }
    public void setAmountpending(double amountpending) { this.amountpending = amountpending; }

    public String getPaymentduedate() { return paymentduedate; }
    public void setPaymentduedate(String paymentduedate) { this.paymentduedate = paymentduedate; }

    public String getInvoiceno() { return invoiceno; }
    public void setInvoiceno(String invoiceno) { this.invoiceno = invoiceno; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public Core_Dealership getDealership() { return dealership; }
    public void setDealership(Core_Dealership dealership) { this.dealership = dealership; }
}