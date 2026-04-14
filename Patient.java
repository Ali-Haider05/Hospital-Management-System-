package com.ali.code;

import java.util.Objects;

public class Patient extends Person{
     private String bloodGroup;
     private String disease;
     private String   admissionDate;
     private String   dischargeDae;
     private  String medicalHistory;

    public Patient(int id, String name, int age, String gender, long phoneNumber, String address,  String bloodGroup,
                   String disease, String admissionDate, String dischargeDae, String medicalHistory) {
        super(id, name, age, gender, phoneNumber, address);

        this.bloodGroup = bloodGroup;
        this.disease = disease;
        this.admissionDate = admissionDate;
        this.dischargeDae = dischargeDae;
        this.medicalHistory = medicalHistory;
    }

    // Methods
    public void admitPatient(int Id,String bloodGroup,String disease,String admissionDate){
        super.id=Id;
        this.bloodGroup=bloodGroup;
        this.disease=disease;
        this.admissionDate=admissionDate;
        System.out.println("Thank you ! patient is Admit :");
    }public void dischargePatient(int patientId,String bloodGroup,String disease,String admissionDate){
        if(super.id==patientId&& Objects.equals(bloodGroup, this.bloodGroup) && Objects.equals(disease, this.disease)
        &&admissionDate.equals(admissionDate)){
            System.out.println("YOUR PATIENT IS DISCHARGE :");
            System.out.println("MEDICAL HISTORY:"
            +this.medicalHistory);
        }
        else{
            System.out.println("Invalid information about patient :");
        }
    }
    public void viewMedicalHistory(int id){
        if(super.id==id){
            System.out.println("Medical History:"+this.medicalHistory);
        }
    }
}
