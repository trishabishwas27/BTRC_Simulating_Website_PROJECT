package org.main.btrc_simulating_website_project.service;

import org.main.btrc_simulating_website_project.model.BtrcUser;
import org.main.btrc_simulating_website_project.model.DivisionHead;
import org.main.btrc_simulating_website_project.model.LicensingOfficer;

/**
 * Holds the two employees this module works for. The application has no login page:
 * the Licensing Officer (User-7) session is opened directly and the Division Head (User-8)
 * dashboard can be opened with the "Switch" button.
 */
public final class Session {
    private static LicensingOfficer licensingOfficer;
    private static DivisionHead divisionHead;

    private Session() { }

    public static LicensingOfficer getLicensingOfficer() {
        if (licensingOfficer == null) {
            for (BtrcUser user : Stores.USERS.readAll()) {
                if (user instanceof LicensingOfficer officer) {
                    licensingOfficer = officer;
                    break;
                }
            }
        }
        return licensingOfficer;
    }

    public static DivisionHead getDivisionHead() {
        if (divisionHead == null) {
            for (BtrcUser user : Stores.USERS.readAll()) {
                if (user instanceof DivisionHead head) {
                    divisionHead = head;
                    break;
                }
            }
        }
        return divisionHead;
    }
}
