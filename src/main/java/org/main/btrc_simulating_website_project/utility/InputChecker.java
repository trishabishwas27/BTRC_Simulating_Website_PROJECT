package org.main.btrc_simulating_website_project.utility;

import java.time.LocalDate;

public class InputChecker {

    // true if the text is not empty and has only digits
    public static boolean onlyDigits(String text){
        if(text.isEmpty()) return false;
        for(int i = 0; i < text.length(); i++){
            if(!Character.isDigit(text.charAt(i))) return false;
        }
        return true;
    }

    // text must be DD-MM-YYYY (example: 05-01-2026), returns null if the text is not a real date
    public static LocalDate parseDate(String text){
        text = text.trim();
        if(text.length() != 10) return null;
        if(text.charAt(2) != '-' || text.charAt(5) != '-') return null;
        String dayText = text.substring(0, 2);
        String monthText = text.substring(3, 5);
        String yearText = text.substring(6);
        if(!onlyDigits(dayText) || !onlyDigits(monthText) || !onlyDigits(yearText)) return null;
        try{
            return LocalDate.of(Integer.parseInt(yearText), Integer.parseInt(monthText), Integer.parseInt(dayText));
        }
        catch(Exception e){
            return null;      // for example 31-02-2026
        }
    }

    public static String dateToText(LocalDate d){
        return String.format("%02d-%02d-%04d", d.getDayOfMonth(), d.getMonthValue(), d.getYear());
    }

    // true if the text is a whole number from min to max
    public static boolean isNumberBetween(String text, int min, int max){
        text = text.trim();
        if(!onlyDigits(text) || text.length() > 3) return false;
        int value = Integer.parseInt(text);
        return value >= min && value <= max;
    }
}
