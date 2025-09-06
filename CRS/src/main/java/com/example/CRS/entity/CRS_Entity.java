package com.example.CRS.entity;

import jakarta.persistence.*;
@Entity
@Table(name = "Recording")
public class CRS_Entity {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
@Column(nullable = false)
private String Aval_Car;
@Column(nullable = false)
private String Customer;
private String Booking;
public CRS_Entity() {}
public CRS_Entity(String Aval_Car,String Customer,String Booking) {
	this.Aval_Car=Aval_Car;
	this.Booking=Booking;
	this.Customer=Customer;
}
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getAval_Car() {
	return Aval_Car;
}
public void setAval_Car(String aval_Car) {
	this.Aval_Car = aval_Car;
}
public String getCustomer() {
	return Customer;
}
public void setCustomer(String customer) {
	this.Aval_Car = customer;
}
public String getBooking() {
	return Booking;
}
public void setBooking(String booking) {
	this.Aval_Car = booking;
}

}
