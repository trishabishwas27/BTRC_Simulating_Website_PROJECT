package org.main.btrc_simulating_website_project.user;

import java.time.LocalDate;

// User-8
public final class DivisionHead extends User {

    public DivisionHead(int id, String name, String gender, String address, String email, LocalDate dob, String pw) {
        super(id, name, gender, address, email, dob, pw);
    }

    @Override
    public String getRole() {
        return "Division Head";
    }
}
