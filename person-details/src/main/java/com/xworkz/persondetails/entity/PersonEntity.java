package com.xworkz.persondetails.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "person_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PersonEntity {
    @Column(name = "id")
    @Id
    private  int id;

    @Column(name = "Name")
    private String name;

    @Column(name="Gender")
    private String gender;

    @Column(name = "Address")
    private String address;

    @Column(name = "Mobile_Number")
    private Long mobileNumber;

    @Column(name = "Adhaar_Number")
    private Long adhaarNumber;

    @Column(name = "Pan_Number")
    private String pan_Number;

    @Column(name = "Email")
    private String email;

}
