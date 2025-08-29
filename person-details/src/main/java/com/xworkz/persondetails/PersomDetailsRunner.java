package com.xworkz.persondetails;

import com.xworkz.persondetails.entity.PersonEntity;
import com.xworkz.persondetails.service.PersonDetailsService;
import com.xworkz.persondetails.service.impl.PersonDetailsServiceImpl;

import java.util.Scanner;

public class PersomDetailsRunner {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            PersonDetailsService service = new PersonDetailsServiceImpl();


            System.out.println("enter the operation you want to execute\n" +
                    "1 for save\n2 for updateMobileNumberById\n3 for Get details by name");


            int choice = sc.nextInt();

            int id;
            String gender;
            String name;
            String address;
            Long mobileNumber;
            Long adhaarNumber;
            String panNumber;
            String email;

            switch (choice) {
                case 1:

                    System.out.println("Enter id");
                    id = sc.nextInt();

                    System.out.println("Enter Name");
                    name = sc.next();

                    System.out.println("Enter Gender");
                    gender = sc.next();

                    System.out.println("Enter Address");
                    address = sc.next();

                    System.out.println("Enter mobile Number");
                    mobileNumber = sc.nextLong();

                    System.out.println("Enter Adhaar number");
                    adhaarNumber = sc.nextLong();

                    System.out.println("Enter Pan Number");
                    panNumber = sc.next();

                    System.out.println("Enter Email");
                    email = sc.next();

                    PersonEntity entity = new PersonEntity(id, name, gender, address, mobileNumber, adhaarNumber, panNumber, email);
                    sc.close();
                    System.out.println(service.save(entity));
                    break;

                case 2:
                    System.out.println("Update mobile number by Id");

                    System.out.println("enter the id to be update");
                    id = sc.nextInt();

                    System.out.println("Enter new mobile number");
                    mobileNumber = sc.nextLong();

                    service.updateMobileNumberById(id, mobileNumber);

                case 3:
                    System.out.println("Get details by name");
                    System.out.println("Enter the name :");
                    sc.nextLine();
                    name = sc.nextLine();
                    System.out.println(service.getDetailsByName(name));
                    break;

            }
        }
    }
}
