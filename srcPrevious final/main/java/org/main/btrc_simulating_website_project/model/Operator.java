package org.main.btrc_simulating_website_project.model;

import java.io.Serializable;

/** A telecom operator that holds / applies for BTRC licenses. */
public class Operator implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String operatorId;   // {PF}
    private String name;
    private String email;
    private String phone;
    private String address;

    public Operator(String operatorId, String name, String email, String phone, String address) {
        this.operatorId = operatorId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    public String getOperatorId() { return operatorId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
}
