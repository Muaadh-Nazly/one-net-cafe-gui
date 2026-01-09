package Test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class AIDValidator {
    String code;
    String name;
    String brand;
    double price;
    int quantity;
    String category;
    LocalDate date;
    String imagePath;

    public AIDValidator(){
    }

    public boolean validateCode(String code){
        String regex="[0-9]+";
        return code.matches(regex);
    }
    public boolean validateName(String name) {
        String regex = "^[A-Za-z\\-\\s]{1,18}$";
        return name.matches(regex);
    }

    public boolean validateBrand(String name) {
        String regex = "^[A-Za-z\\-\\s]{1,18}$";
        return name.matches(regex);
    }

    public boolean validatePrice(String price){
        String regex = "[0-9]+\\.([0-9]+)";
        return price.matches(regex);
    }

    public boolean validateQuantity(String quantity){
        String regex = "[0-9]+";
        return quantity.matches(regex);
    }
    public boolean validateCategory(String category){
        String regex ="^[A-Za-z\\-\\s]{1,18}$";
        return category.matches(regex);
    }
    public boolean validateDate(String date) {
        String regex = "^\\d{4}-\\d{2}-\\d{2}$";
        if (!date.matches(regex)) {
            return false;
        }
        try {
            LocalDate givenDate = LocalDate.parse(date);
            LocalDate currentDate = LocalDate.now();
            return !givenDate.isAfter(currentDate);
        }catch (DateTimeParseException ignored){
            return false;
        }
    }
    public boolean validateImagePath(String path) {
        String regex = ".+\\.(png|jpe?g)$";
        return path.matches(regex);
    }




}
