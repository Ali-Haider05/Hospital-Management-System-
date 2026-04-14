package com.ali.code;

import java.util.Scanner;

public class Bill_Class {
    public int billId;
    private String patient;
    private int consultationFee;
    private int medicineCharges;
    private int roomCharges;
    private int totalAmount;
    private String paymentStaus;

    public Bill_Class(String patientName, int billId) {
        this.patient=patientName;
        this.billId=billId;
    }

    //  Methods
    public void generateBill(){
        System.out.println("Patient Name:"+this.patient);
        System.out.println("Bill ID:"+this.billId);
        System.out.println("Total Bill !: "+this.totalAmount);
    }
    public  void calculateTotal(int medicineCharges,int roomCharges,int consultationFee){
      this.totalAmount=medicineCharges+roomCharges+consultationFee;

    }
    public void makePayment(){
        char choice;
        System.out.println("C for cash payment and O for online payment:");
        Scanner sc=new Scanner(System.in);
        choice=sc.next().charAt(0);
        if(choice=='C'||choice=='c'){
            System.out.println("Pay your payment ! Your Total bill is  "+this.totalAmount);
        }
        else if(choice=='O'||choice=='o') {
            int accountNumber;
            System.out.println("Enter your account number!");
            accountNumber=sc.nextInt();
            System.out.println("Thank you ! your bill is payed");
        }
        else {
            System.out.println("Invalid choice:");
        }
    }
}
