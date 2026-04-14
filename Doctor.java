package com.ali.code;
public class Doctor extends Person {

    private String specialization;
    private int salary;
    private String availabilityStatus;

    public Doctor(int id, String name, int age, String gender,
                  long phoneNumber, String address, String specialization, int salary, String availabilityStatus) {
        super(id, name, age, gender, phoneNumber, address);
        this.specialization = specialization;
        this.salary = salary;
        this.availabilityStatus = availabilityStatus;
    }

    public void setAvailabilityStatus(String availability){
        this.availabilityStatus = availability;
        System.out.println("Availability updated.");
    }

}
