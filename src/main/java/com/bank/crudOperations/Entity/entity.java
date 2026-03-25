package com.bank.crudOperations.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table (name="customer_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class entity {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
private String pin;
private String name;
private String gender;
private String address;
private long phonenumber;
private double balance;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getPin() {
    return pin;
}
public void setPin(String pin) {
    this.pin = pin;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
public long getPhonenumber() {
	return phonenumber;
}
public void setPhonenumber(long phonenumber) {
	this.phonenumber = phonenumber;
}
public double getBalance() {
	return balance;
}
public void setBalance(double balance) {
	this.balance = balance;
}


}
