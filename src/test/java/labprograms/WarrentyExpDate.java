package labprograms;

import java.time.LocalDate;
import java.time.Period;

public class WarrentyExpDate {
    public static void main(String[] args) {
        LocalDate purchaseDate = LocalDate.of(2025, 4, 12);
        Period warrantyPeriod = Period.ofYears(1);

        LocalDate expiryDate = purchaseDate.plus(warrantyPeriod);

        System.out.println("Warranty expires on: " + expiryDate);
    }
}
