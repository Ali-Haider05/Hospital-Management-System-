package com.ali.code;

 abstract  class Person {
     protected int id;
     protected String name;
     protected int age;
     protected String gender;
     protected long phoneNumber;
     protected String address;

     public Person(int id, String name, int age, String gender, long phoneNumber, String address) {
         this.id = id;
         this.name = name;
         this.age = age;
         this.gender = gender;
         this.phoneNumber = phoneNumber;
         this.address = address;
     }

     public void displayInfo() {
         System.out.println("ID:" + this.id);
         System.out.println("Name:" + this.name);
         System.out.println("Age:" + this.age);
         System.out.println("Gender:" + this.gender);
         System.out.println("PhoneNumber:" + this.phoneNumber);
         System.out.println("Address :" + this.address);
     }

     public int getId() {
         return id;
     }

     public void setId(int id) {
         this.id = id;
     }

     public String getName() {
         return name;
     }

     public void setName(String name) {
         this.name = name;
     }

     public int getAge() {
         return age;
     }

     public void setAge(int age) {
         this.age = age;
     }

     public String getGender() {
         return gender;
     }

     public void setGender(String gender) {
         this.gender = gender;
     }

     public long getPhoneNumber() {
         return phoneNumber;
     }

     public void setPhoneNumber(long phoneNumber) {
         this.phoneNumber = phoneNumber;
     }

     public String getAddress() {
         return address;
     }

     public void setAddress(String address) {
         this.address = address;
     }
 }



