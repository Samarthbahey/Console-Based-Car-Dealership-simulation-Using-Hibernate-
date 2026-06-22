package com.pojo;

import javax.persistence.*;

@Entity
@Table(name = "car")
public class Car {

    @Id
    @Column(name = "carno")
    private int carno;

    @Column(name = "car_brand")
    private String carbrand;

    @Column(name = "car_name")
    private String carname;

    @Column(name = "car_color")
    private String carcolor;

    @Column(name = "car_type")
    private String cartype;

    @Column(name = "car_model")
    private String carmodel;

    @Column(name = "available_stock")
    private int availablecarstock;

    @Column(name = "car_price")
    private double carprice;

    @ManyToOne
    @JoinColumn(name = "dealership_name")  // FK column
    private Core_Dealership dealership;

    // Default Constructor
    public Car() {
        super();
    }

    // Parameterized Constructor
    public Car(int carno, String carbrand, String carname, String carcolor,
               String cartype, String carmodel, int availablecarstock, double carprice) {
        super();
        this.carno = carno;
        this.carbrand = carbrand;
        this.carname = carname;
        this.carcolor = carcolor;
        this.cartype = cartype;
        this.carmodel = carmodel;
        this.availablecarstock = availablecarstock;
        this.carprice = carprice;
    }

    // 🔥 IMPORTANT (MISSING IN YOUR CODE)
    public Core_Dealership getDealership() {
        return dealership;
    }

    public void setDealership(Core_Dealership dealership) {
        this.dealership = dealership;
    }

    @Override
    public String toString() {
        return "Car [carno=" + carno + ", carbrand=" + carbrand + ", carname=" + carname +
                ", carcolor=" + carcolor + ", cartype=" + cartype + ", carmodel=" + carmodel +
                ", availablecarstock=" + availablecarstock + ", carprice=" + carprice + "]";
    }

    // Getters and Setters
    public int getCarno() {
        return carno;
    }

    public void setCarno(int carno) {
        this.carno = carno;
    }

    public String getCarbrand() {
        return carbrand;
    }

    public void setCarbrand(String carbrand) {
        this.carbrand = carbrand;
    }

    public String getCarname() {
        return carname;
    }

    public void setCarname(String carname) {
        this.carname = carname;
    }

    public String getCarcolor() {
        return carcolor;
    }

    public void setCarcolor(String carcolor) {
        this.carcolor = carcolor;
    }

    public String getCartype() {
        return cartype;
    }

    public void setCartype(String cartype) {
        this.cartype = cartype;
    }

    public String getCarmodel() {
        return carmodel;
    }

    public void setCarmodel(String carmodel) {
        this.carmodel = carmodel;
    }

    public int getAvailablecarstock() {
        return availablecarstock;
    }

    public void setAvailablecarstock(int availablecarstock) {
        this.availablecarstock = availablecarstock;
    }

    public double getCarprice() {
        return carprice;
    }

    public void setCarprice(double carprice) {
        this.carprice = carprice;
    }
}