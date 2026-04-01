package utility;

import java.util.Scanner;

public class InputValidation {
    public static boolean numberInputValidation (String input){
        if(input == null){
            System.out.println("No input");
            return false;
        }

        try{
            Integer.parseInt(input);
            return true;
        } catch (NumberFormatException e){
            System.out.println("Invalid input. Please enter a valid number.\n");
            return false;
        }
    }
}
