package com.constructor_and_method_overloading;



public class MethodOverloading {

    private String name;
    private long mobileNo;

    // Constructor 1: फक्त नाव घेतो, mobileNo साठी दुसऱ्या constructor ला कॉल करतो
    public MethodOverloading(String name) {
        this(name, 0L);
    }

    // Constructor 2: दोन्ही values set करतो
    public MethodOverloading(String name, long mobileNo) {
        this.name = name;
        this.mobileNo = mobileNo;
        System.out.println("Name: " + this.name + ", Mobile: " + this.mobileNo);
    }

    // Overloaded main method (स्वतः कॉल करता येते)
    public static void main(int x) {
        System.out.println("Overloaded main called with int: " + x);
    }
    
    // Overloaded pay method (स्वतः कॉल करता येते)
    int pay(int amount) {
        System.out.println("Cash/UPI payment of ₹" + amount);
        return amount;
    }

    // Overloaded pay method (स्वतः कॉल करता येते)
    double pay(double cardNumber, double amount) {
        System.out.println("Card " + cardNumber + " payment of ₹" + amount);
        return amount;
    }

    public static void main(String[] args) {
    	
    	MethodOverloading obj1 = new MethodOverloading("Krushna");
    	MethodOverloading obj2 = new MethodOverloading("Krushna", 8459562054L);
        main(50);
        obj1.pay(500);
        obj1.pay(434233,3244);
    }
}