package org.main.btrc_simulating_website_project.utility;

import org.main.btrc_simulating_website_project.nonuser.*;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;

public class DataBaseProcessor {

    // ---------- file names ----------
    private static final String LICENSE_FILE = "Licenses.bin";
    private static final String REQUEST_FILE = "LicenseRequests.bin";
    private static final String COMPLAINT_FILE = "ComplaintCases.bin";
    private static final String PROJECT_FILE = "Projects.bin";

    // ---------- common code: write ONE object at the end of a file ----------
    private static void writeObjectToFile(String fileName, Object obj){
        try {
            File f = new File(fileName);
            FileOutputStream fos = null;
            ObjectOutputStream oos = null;

            if(f.exists()){
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            }
            else{
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(obj);
            oos.close();
        }
        catch(Exception e){
            AlertBox.showError("Could not write to file: " + fileName);
        }
    }

    // ---------- common code: read ALL objects of a file ----------
    private static ArrayList<Object> readAllObjectsFromFile(String fileName){
        ArrayList<Object> list = new ArrayList<Object>();
        File f = new File(fileName);
        if(!f.exists()){
            return list;
        }

        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            while(true){
                list.add( ois.readObject() );
            }
        }
        catch(EOFException e){
            // reaching the end of the file ends the loop here
        }
        catch(Exception e){
            AlertBox.showError("Could not read file: " + fileName);
        }
        try {
            ois.close();
        }
        catch(Exception e2){

        }
        return list;
    }

    // ---------- License ----------
    public static ArrayList<License> loadAllLicenses(){
        ArrayList<License> list = new ArrayList<License>();
        for(Object o : readAllObjectsFromFile(LICENSE_FILE)){
            list.add( (License) o );
        }
        return list;
    }

    public static void saveLicense(License x){
        writeObjectToFile(LICENSE_FILE, x);
    }

    // used after a record is changed: delete the old file and write the whole list again
    public static void rewriteAllLicenses(ArrayList<License> list){
        new File(LICENSE_FILE).delete();
        for(License x : list){
            writeObjectToFile(LICENSE_FILE, x);
        }
    }

    // records are never deleted, so (count + 1) is always a new number
    public static String nextLicenseNumber(){
        return String.format("LIC-%04d", loadAllLicenses().size() + 1);
    }

    // ---------- LicenseRequest ----------
    public static ArrayList<LicenseRequest> loadAllLicenseRequests(){
        ArrayList<LicenseRequest> list = new ArrayList<LicenseRequest>();
        for(Object o : readAllObjectsFromFile(REQUEST_FILE)){
            list.add( (LicenseRequest) o );
        }
        return list;
    }

    public static void saveLicenseRequest(LicenseRequest x){
        writeObjectToFile(REQUEST_FILE, x);
    }

    // used after a record is changed: delete the old file and write the whole list again
    public static void rewriteAllLicenseRequests(ArrayList<LicenseRequest> list){
        new File(REQUEST_FILE).delete();
        for(LicenseRequest x : list){
            writeObjectToFile(REQUEST_FILE, x);
        }
    }

    // records are never deleted, so (count + 1) is always a new number
    public static String nextRequestId(){
        return String.format("REQ-%04d", loadAllLicenseRequests().size() + 1);
    }

    // ---------- ComplaintCase ----------
    public static ArrayList<ComplaintCase> loadAllComplaintCases(){
        ArrayList<ComplaintCase> list = new ArrayList<ComplaintCase>();
        for(Object o : readAllObjectsFromFile(COMPLAINT_FILE)){
            list.add( (ComplaintCase) o );
        }
        return list;
    }

    public static void saveComplaintCase(ComplaintCase x){
        writeObjectToFile(COMPLAINT_FILE, x);
    }

    // used after a record is changed: delete the old file and write the whole list again
    public static void rewriteAllComplaintCases(ArrayList<ComplaintCase> list){
        new File(COMPLAINT_FILE).delete();
        for(ComplaintCase x : list){
            writeObjectToFile(COMPLAINT_FILE, x);
        }
    }

    // records are never deleted, so (count + 1) is always a new number
    public static String nextTicketId(){
        return String.format("TKT-%04d", loadAllComplaintCases().size() + 1);
    }

    // ---------- Project ----------
    public static ArrayList<Project> loadAllProjects(){
        ArrayList<Project> list = new ArrayList<Project>();
        for(Object o : readAllObjectsFromFile(PROJECT_FILE)){
            list.add( (Project) o );
        }
        return list;
    }

    public static void saveProject(Project x){
        writeObjectToFile(PROJECT_FILE, x);
    }

    // used after a record is changed: delete the old file and write the whole list again
    public static void rewriteAllProjects(ArrayList<Project> list){
        new File(PROJECT_FILE).delete();
        for(Project x : list){
            writeObjectToFile(PROJECT_FILE, x);
        }
    }

    // records are never deleted, so (count + 1) is always a new number
    public static String nextProjectId(){
        return String.format("PRJ-%04d", loadAllProjects().size() + 1);
    }

    // The license registry belongs to another part of the project (U4-4).
    // To let the renewal screen work, two sample licenses are written the first time the program runs.
    public static void createSampleLicensesIfNeeded(){
        if(new File(LICENSE_FILE).exists()){
            return;
        }
        saveLicense(new License("LIC-0001", "Padma Telecom Ltd.", "ISP", LocalDate.now().minusYears(4), LocalDate.now().plusMonths(2), 7001));
        saveLicense(new License("LIC-0002", "Meghna Broadband Ltd.", "Mobile Network Operator", LocalDate.now().minusYears(2), LocalDate.now().plusYears(3), 7001));
    }
}
