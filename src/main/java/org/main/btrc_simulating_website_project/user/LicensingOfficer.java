package org.main.btrc_simulating_website_project.user;

import java.time.LocalDate;

// User-7
public final class LicensingOfficer extends User {

    public LicensingOfficer(int id, String name, String gender, String address, String email, LocalDate dob, String pw) {
        super(id, name, gender, address, email, dob, pw);
    }

    @Override
    public String getRole() {
        return "Licensing Officer";
    }
}
