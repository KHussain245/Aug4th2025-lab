package labprograms;

import java.time.LocalDate;
import java.time.Period;

public class FullNameAndAge {
    String firstName = "Khaja Husain";
    String lastName = "Shaik";
    LocalDate dob = LocalDate.of(2002, 7, 25);

    public void printDetails() {
        String fullName = firstName + " " + lastName;
        int age = Period.between(dob, LocalDate.now()).getYears();

        System.out.println("Full Name: " + fullName);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
    	FullNameAndAge a = new FullNameAndAge();
        a.printDetails();
    }
}
