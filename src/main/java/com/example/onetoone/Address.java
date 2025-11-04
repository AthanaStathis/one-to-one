package com.example.onetoone;

import jakarta.persistence.*;

@Entity(name = "Address")
@Table(name = "address")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "city",
            nullable = false,
            updatable = false,
            columnDefinition = "VARCHAR_CASESENSITIVE")
    private String city;

    @Column(name = "road",
            nullable = false,
            updatable = false,
            columnDefinition = "VARCHAR_CASESENSITIVE")
    private String road;

    @Column(name = "number",
            nullable = false,
            updatable = false,
            columnDefinition = "VARCHAR_CASESENSITIVE")
    private String number;

    @Column(name = "zip_code",
            nullable = false,
            updatable = false,
            columnDefinition = "VARCHAR_CASESENSITIVE")
    private String zipCode;

    public Address() {
    }

    public Address(String city, String road, String number, String zipCode) {
        this.city = city;
        this.road = road;
        this.number = number;
        this.zipCode = zipCode;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getRoad() {
        return road;
    }

    public void setRoad(String road) {
        this.road = road;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    @Override
    public String toString() {
        return "Address{" +
                "id=" + id +
                ", city='" + city + '\'' +
                ", road='" + road + '\'' +
                ", number='" + number + '\'' +
                ", zipCode='" + zipCode + '\'' +
                '}';
    }
}
