package br.com.classes;

import java.util.ArrayList;
import java.util.List;

public class StudentValidation {
    public static List<String> validationRegister(Student student){
        
        List<String> emptyFields = new ArrayList<>();
        
        //First Name
        if (student.getFirstName() == null || student.getFirstName().trim().isEmpty()) {
            emptyFields.add("The first name is required");
        } else if (student.getFirstName().trim().length() > 80) {
            emptyFields.add("The first name must have a maximum of 80 characters");
        }
        
        //Last Name
        if (student.getLastName() == null || student.getLastName().trim().isEmpty()) {
            emptyFields.add("The last name is required");
        } else if (student.getLastName().trim().length() > 200) {
            emptyFields.add("The last name must have a maximum of 200 characters");
        }
        
        //Age
        if (student.getAge() == null ) {
            emptyFields.add("The age is required");
        } else if (student.getAge() > 160) {
            emptyFields.add("The maximum age is 160 years.");
        }
        
        //Address
        if (student.getAddress() == null || student.getAddress().trim().isEmpty()) {
            emptyFields.add("The address is required");
        } else if (student.getAddress().trim().length() > 200) {
            emptyFields.add("The address must not exceed 200 characters.");
        }

        //Phone Number 
        if (student.getPhoneNumber() == null || student.getPhoneNumber().trim().isEmpty()) {
            emptyFields.add("The phone number is required");
        } else if (student.getPhoneNumber().trim().length() > 15
                || !student.getPhoneNumber().trim().matches("\\(\\d{2}\\) ?\\d{5}-\\d{4}")) {
            emptyFields.add("Enter the phone number in the format (xx) xxxxx-xxxx.");
        }

        return emptyFields;
    }
}
