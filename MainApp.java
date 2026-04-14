package com.ali.code;

import java.util.Scanner;

public class MainApp {

    static Person[] persons;
    static int personCount = 0;


    static int display() {
        boolean check;
        int choice;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("\n========= HOSPITAL SYSTEM =========");
            System.out.println("PRESS 1 - ADMIT PATIENT");
            System.out.println("PRESS 2 - APPOINTMENT");
            System.out.println("PRESS 3 - MEDICAL RECORD");
            System.out.println("PRESS 4 - CALCULATE BILL");
            System.out.println("PRESS 5 - ADD DOCTOR");
            System.out.println("PRESS 6 - ADD PERSON");
            System.out.println("PRESS 7 - STAFF MANAGEMENT");
            System.out.println("PRESS 8 - DISPLAY ALL PERSONS");
            System.out.println("===================================");
            System.out.print("Enter your choice (1-8): ");
            check = false;
            choice = sc.nextInt();
            if (choice >= 1 && choice <= 8) {
                check = true;
            } else {
                System.out.println("Invalid choice! Enter Again.");
            }
        } while (!check);
        return choice;
    }
    static void displayAllPersons() {
        if (personCount == 0) {
            System.out.println("No persons added yet!");
            return;
        }
        System.out.println("\n===== ALL PERSONS IN HOSPITAL =====");
        for (int i = 0; i < personCount; i++) {
            System.out.println("\n--- Person " + (i + 1) + " ---");
            persons[i].displayInfo();
            // Check type using instanceof
            if (persons[i] instanceof Doctor) {
                System.out.println("Type: Doctor");
            } else if (persons[i] instanceof Patient) {
                System.out.println("Type: Patient");
            } else if (persons[i] instanceof Staff) {
                System.out.println("Type: Staff");
            }
        }
        System.out.println("===================================");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char newChoice;

        // Array size user se lo
        System.out.print("Enter max number of persons for hospital: ");
        int size = sc.nextInt();
        persons = new Person[size];

        System.out.println("Hospital system started! Capacity: " + size);

        do {
            int userChoice = display();
            switch (userChoice) {
                case 1: {
                    int choice;
                    System.out.println("1 - Check Patient | 2 - Add Patient:");
                    choice = sc.nextInt();

                    if (choice == 1) {
                        // Discharge existing patient
                        int patientId;
                        String bloodGroup, disease,admissionDate;
                        System.out.println("Enter patient Id, Blood group, Admission date, Disease:");
                        patientId = sc.nextInt();
                        sc.nextLine();
                        bloodGroup = sc.nextLine();
                        sc.nextLine();
                        admissionDate = sc.nextLine();
                        sc.nextLine();
                        disease = sc.nextLine();

                        // Find patient in array
                        boolean found = false;
                        for (int i = 0; i < personCount; i++) {
                            if (persons[i] instanceof Patient && persons[i].getId() == patientId) {
                                ((Patient) persons[i]).dischargePatient(patientId, bloodGroup, disease, admissionDate);
                                found = true;
                                break;
                            }
                        }
                        if (!found) System.out.println("Patient not found!");

                    } else if (choice == 2) {
                        // Add new patient to array
                        if (personCount >= persons.length) {
                            System.out.println("Hospital is full! Cannot add more persons.");
                            break;
                        }
                        int id,age;
                        String admissionDate, dischargeDate;
                        String name, bloodGroup, disease, gender, address, medicalHistory;
                        long phone;

                        System.out.println("Enter ID, Name, Age, Gender, Phone, Address:");
                        id = sc.nextInt();
                        sc.nextLine();
                        name = sc.nextLine();
                        age = sc.nextInt();
                        sc.nextLine();
                        gender = sc.nextLine();
                        phone = sc.nextLong();
                        sc.nextLine();
                        address = sc.nextLine();

                        System.out.println("Enter Blood Group, Disease, Admission Date, Discharge Date, Medical History:");
                        bloodGroup = sc.next();
                        sc.nextLine();
                        disease = sc.next();
                        admissionDate = sc.nextLine();
                        dischargeDate = sc.nextLine();
                        sc.nextLine();
                        medicalHistory = sc.nextLine();

                        Patient p = new Patient(id, name, age, gender, phone, address,
                                bloodGroup, disease, admissionDate, dischargeDate, medicalHistory);
                        p.admitPatient(id, bloodGroup, disease, admissionDate);
                        persons[personCount] = p;
                        personCount++;
                        System.out.println("Patient added to system! Total persons: " + personCount);

                    } else {
                        System.out.println("Invalid choice!");
                    }
                    break;
                }
                // CASE 2: APPOINTMENT

                case 2: {
                    Appointment object2 = new Appointment();
                    int choice;
                    System.out.println("1 - Schedule Appointment | 2 - Cancel Appointment:");
                    choice = sc.nextInt();

                    if (choice == 1) {
                        int appointmentId;
                        String appointmentTime, appointmentDate;
                        String doctorName, patientName, status;
                        System.out.println("Enter Appointment Id, Doctor Name, Patient Name, Status, Time, Date:");
                        appointmentId = sc.nextInt();
                        doctorName = sc.next();
                        patientName = sc.next();
                        status = sc.next();
                        appointmentTime = sc.nextLine();
                        sc.nextLine();
                        appointmentDate = sc.nextLine();
                        object2.scheduleAppointment(appointmentId, patientName, doctorName,
                                appointmentDate, appointmentTime, status);
                    } else {
                        int recordId;
                        String admissionDate;
                        String doctorName;
                        System.out.println("Enter Record Id, Admission Date, Doctor Name:");
                        recordId = sc.nextInt();
                        sc.nextLine();
                        admissionDate = sc.nextLine();
                        doctorName = sc.next();
                        object2.cancelAppointment(recordId, doctorName, admissionDate);
                    }
                    break;
                }
                // CASE 3: MEDICAL RECORD
                case 3: {
                    MedicalRecord object3 = new MedicalRecord();
                    int choice;
                    System.out.println("1 - Add Record | 2 - Update Record | 3 - View Record:");
                    choice = sc.nextInt();

                    if (choice == 1) {
                        int recordID;
                        String visitDate;
                        String patient, doctor, diagnosis, prescription, testReports;
                        System.out.println("Enter Record ID, Patient, Doctor, Diagnosis, Prescription, Test Reports, Visit Date:");
                        recordID = sc.nextInt();
                        sc.nextLine();
                        patient = sc.nextLine();
                        sc.nextLine();
                        doctor = sc.nextLine();
                        sc.nextLine();
                        diagnosis = sc.nextLine();
                        sc.nextLine();
                        prescription = sc.nextLine();
                        sc.nextLine();
                        testReports = sc.nextLine();
                        sc.nextLine();
                        visitDate = sc.nextLine();
                        object3.addRecord(recordID, patient, diagnosis, doctor, prescription, visitDate);

                    } else if (choice == 2) {
                        int recordID;
                        String patient, prescription, testReports;
                        System.out.println("Enter Record ID, Prescription, Test Reports, Patient Name:");
                        recordID = sc.nextInt();
                        sc.nextLine();
                        prescription = sc.nextLine();
                        sc.nextLine();
                        testReports = sc.nextLine();
                        sc.nextLine();
                        patient = sc.nextLine();
                        object3.updateRecord(recordID, patient, testReports, prescription);

                    } else if (choice == 3) {
                        int recordID;
                        System.out.print("Enter Record ID: ");
                        recordID = sc.nextInt();
                        object3.viewRecord(recordID);
                    } else {
                        System.out.println("Invalid choice!");
                    }
                    break;
                }

                // CASE 4: BILL

                case 4: {
                    String patientName;
                    int billId, roomCharge, medicineCharges, consultationFee;
                    System.out.println("Enter Patient Name and Bill ID:");
                    sc.nextLine();
                    patientName = sc.nextLine();
                    billId = sc.nextInt();
                    System.out.println("Enter Room Charges, Medicine Charges, Consultation Fee:");
                    roomCharge = sc.nextInt();
                    medicineCharges = sc.nextInt();
                    consultationFee = sc.nextInt();
                    Bill_Class object4 = new Bill_Class(patientName, billId);
                    object4.calculateTotal(medicineCharges, roomCharge, consultationFee);
                    object4.generateBill();
                    object4.makePayment();
                    break;
                }


                // CASE 5: DOCTOR

                case 5: {
                    if (personCount >= persons.length) {
                        System.out.println("Hospital is full!");
                        break;
                    }
                    int doctorId, salary, age;
                    String name, specialization, status, gender, address;
                    long phone;

                    System.out.println("Enter ID, Name, Age, Gender, Phone, Address:");
                    doctorId = sc.nextInt();
                    sc.nextLine();
                    name = sc.nextLine();
                    age = sc.nextInt();
                    sc.nextLine();
                    gender = sc.nextLine();
                    phone = sc.nextLong();
                    sc.nextLine();
                    address = sc.nextLine();

                    System.out.println("Enter Specialization, Salary, Availability Status:");
                    sc.nextLine();
                    specialization = sc.nextLine();
                    salary = sc.nextInt();
                    sc.nextLine();
                    status = sc.nextLine();

                    Doctor d = new Doctor(doctorId, name, age, gender, phone, address,
                            specialization, salary, status);
                    persons[personCount] = d;
                    personCount++;
                    System.out.println("Doctor added! Total persons: " + personCount);
                    break;
                }


                // CASE 6: PERSON (General)
                case 6: {
                    if (personCount >= persons.length) {
                        System.out.println("Hospital is full!");
                        break;
                    }
                    int personID, age;
                    String name, gender, address;
                    long phoneNumber;

                    System.out.println("Add as: 1 - Doctor | 2 - Patient | 3 - Staff:");
                    int typeChoice = sc.nextInt();

                    System.out.println("Enter ID, Name, Age, Gender, Phone, Address:");
                    personID = sc.nextInt();
                    sc.nextLine();
                    name = sc.nextLine();
                    age = sc.nextInt();
                    sc.nextLine();
                    gender = sc.nextLine();
                    phoneNumber = sc.nextLong();
                    sc.nextLine();
                    address = sc.nextLine();

                    if (typeChoice == 1) {
                        String spec, avail;
                        int sal;
                        System.out.println("Enter Specialization, Salary, Status:");
                        sc.nextLine();
                        spec = sc.nextLine();
                        sal = sc.nextInt();
                        sc.nextLine();
                        avail = sc.next();
                        persons[personCount] = new Doctor(personID, name, age, gender, phoneNumber, address, spec, sal, avail);
                    } else if (typeChoice == 2) {
                        String bg, disease, mh;
                        String ad, dd;
                        System.out.println("Enter Blood Group, Disease, Admission Date, Discharge Date, Medical History:");
                        sc.nextLine();
                        bg = sc.nextLine();
                        sc.nextLine();
                        disease = sc.nextLine();
                        sc.nextLine();
                        ad = sc.nextLine();
                        sc.nextLine();
                        dd = sc.nextLine();
                        sc.nextLine();
                        mh = sc.nextLine();
                        persons[personCount] = new Patient(personID, name, age, gender, phoneNumber, address, bg, disease, ad, dd, mh);
                    } else if (typeChoice == 3) {
                        String role;
                        int sal;
                        System.out.println("Enter Role, Salary:");
                        sc.nextLine();
                        role = sc.nextLine();
                        sal = sc.nextInt();
                        persons[personCount] = new Staff(personID, name, age, gender, phoneNumber, address, role, sal);
                    } else {
                        System.out.println("Invalid type!");
                        break;
                    }

                    persons[personCount].displayInfo();
                    personCount++;
                    System.out.println("Person added! Total: " + personCount);
                    break;
                }

                // CASE 7: STAFF
                case 7: {
                    int choice;
                    System.out.println("1 - Add Staff | 2 - View Staff:");
                    choice = sc.nextInt();

                    if (choice == 1) {
                        if (personCount >= persons.length) {
                            System.out.println("Hospital is full!");
                            break;
                        }
                        int staffID, salary, age;
                        String role, name, gender, address;
                        long  phone;
                        System.out.println("Enter ID, Name, Age, Gender, Phone, Address:");
                        staffID = sc.nextInt();
                        sc.nextLine();
                        name = sc.nextLine();
                        age = sc.nextInt();
                        sc.nextLine();
                        gender = sc.nextLine();
                        phone = sc.nextLong();
                        sc.nextLine();
                        address = sc.nextLine();
                        System.out.println("Enter Role, Salary:");
                        sc.nextLine();
                        role = sc.nextLine();
                        salary = sc.nextInt();
                        Staff s = new Staff(staffID, name, age, gender, phone, address, role, salary);
                        persons[personCount] = s;
                        personCount++;
                        System.out.println("Staff added! Total persons: " + personCount);

                    } else if (choice == 2) {
                        System.out.println("\n===== STAFF LIST =====");
                        boolean found = false;
                        for (int i = 0; i < personCount; i++) {
                            if (persons[i] instanceof Staff) {
                                persons[i].displayInfo();
                                System.out.println("-----");
                                found = true;
                            }
                        }
                        if (!found) System.out.println("No staff found!");
                    }
                    break;
                }


                // CASE 8: DISPLAY ALL
                case 8: {
                    displayAllPersons();
                    break;
                }

                default:
                    System.out.println("Invalid Choice!");
                    break;
            }

            System.out.println("\n--- Press 'y' to continue, any other key to exit ---");
            newChoice = sc.next().charAt(0);

        } while (newChoice == 'y' || newChoice == 'Y');

        System.out.println("Thank you for using Hospital System!");
    }
}