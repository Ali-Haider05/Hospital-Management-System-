package com.ali.code;

public class Staff extends Person {
    private String role;//Receptionist, Nurse,Accountant
    private int salary;
    // Method

    public boolean isValidStaffID(int staffID){

        return (super.id==staffID);
    }
    public Staff(int staffID,String name,int age,String gender,long mobileNumber
                 ,String address,String role, int salary) {
        super(staffID,name,age,gender,mobileNumber,address);
        this.role = role;
        this.salary = salary;
      super.displayInfo();
        System.out.println("Staff Role:"+this.role);
        System.out.println("Staff Salary:"+this.salary);
    }

    public Staff() {
         this(0,null,0,"",0,"","",0);
    }

    public int getStaffID() {

        return super.id;
    }

    public void setStaffID(int staffID) {
        super.id = staffID;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }


}
