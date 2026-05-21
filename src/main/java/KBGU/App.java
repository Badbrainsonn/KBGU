package KBGU;

import java.util.Scanner;

public class App {
    Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Domain objects
        // products(id, name, description, portionWeight, fats, carbs, proteins, calories, sugar)
        // entries(id, product_id, portionAmount, date_time (timestamp)) todo create this class and use LocalDateTime for timestamp
        // add products, remove products: console first -> read from file
        // add entries, remove entries, get total calories and stats per time range

        System.out.println("Hello!");
        System.out.println("To add a product, enter in the field:");
        System.out.println("Enter the barcode number from the product packaging.");
        String id = sc.nextLine();
        System.out.println("Enter the product name.");
        String name = sc.nextLine();
        System.out.println("Add a product description");
        String description = sc.nextLine();
        System.out.println("Now add protein, fats, carbohydrates, protein, and sugar.");
        Double fats = sc.nextDouble();
        Double carbs = sc.nextDouble();
        Double sugar = sc.nextDouble();
        System.out.println("And finally, add calories and serving size.");
        Double calories = sc.nextDouble();
        Double portionWeight = sc.nextDouble();


        while (true) {
            if (id.matches("\\d+")) {
                System.out.println("Correct" + id);
            }else{
                System.out.println("Incorrect data entered");
            }

            if (name.matches("[a-zA-Zа-яА-Я]")){
                System.out.println("Correct" + name);

            }else{
                System.out.println("Incorrect data entered. Enter the product name");
            }
            if (description.matches("[a-zA-Zа-яА-Я]")){

            }else{
                System.out.println("Incorrect data entered. Enter the product description");
            }
            try{
                Double.parseDouble(fats);
                System.out.println("Correct" + fats);
            }
            catch (NumberFormatException  e){
            System.out.println("Incorrect data entered");


            {


            }


        }

    }


    // 1. dobavit product
    // 2. vnesti zapis

    // todo use Scanner to take user input
    // todo validate user input (check if valid option + non-character input)
    // todo if validation fails print "invalid input, try again" and ask another user input
}


