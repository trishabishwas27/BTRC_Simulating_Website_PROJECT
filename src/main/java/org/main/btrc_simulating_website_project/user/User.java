package org.main.btrc_simulating_website_project.user;

import java.io.Serializable;
import java.time.LocalDate;

// NOTE FOR THE TEAM: the whole project needs only ONE User class.
// If a teammate already has it, delete this one and make LicensingOfficer / DivisionHead extend the team's User.
public abstract class User implements Serializable {
    protected final int id;
    protected final String name, gender;
    protected String address, email, pw;
    protected final LocalDate dob;

    public User(int id, String name, String gender, String address, String email, LocalDate dob, String pw) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.address = address;
        this.email = email;
        this.dob = dob;
        this.pw = pw;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPw() {
        return pw;
    }

    public LocalDate getDob() {
        return dob;
    }

    // every user of this part is an employee
    public String getUserType() {
        return "Employee";
    }

    // each child class must give its own role name
    public abstract String getRole();

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", address='" + address + '\'' +
                ", email='" + email + '\'' +
                ", dob=" + dob +
                '}';
    }
}
