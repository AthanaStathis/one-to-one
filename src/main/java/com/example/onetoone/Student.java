package com.example.onetoone;

import jakarta.persistence.*;

import java.util.UUID;

@Entity(name = "Student")
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


    @Column(name = "first_name",
            nullable = false,
            columnDefinition = "VARCHAR_CASESENSITIVE")
    private String firstName;


    @Column(name = "last_name",
            nullable = false,
            columnDefinition = "VARCHAR_CASESENSITIVE")
    private String lastName;


    @Column(name = "email",
            nullable = false,
            columnDefinition = "VARCHAR_CASESENSITIVE")
    private String email;


    @Column(name = "age",
            nullable = false,
            columnDefinition = "INTEGER")
    private int age;

//    @OneToOne(cascade = CascadeType.ALL)
//    @JoinColumn(name = "address",
//                nullable = true,
//                columnDefinition = "VARCHAR_CASESENSITIVE",
//    referencedColumnName = "id")
//    Address address;


    public Student() {
    }

    public Student(String firstName, String lastName, String email, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                '}';
    }
}
