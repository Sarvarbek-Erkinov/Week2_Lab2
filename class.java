import java.util.Scanner;

public class MoodChecker {
    public static void main(String[] args){

        //Problem 10
//        Scanner input = new Scanner(System.in);
//        double deposit = 1000;
//        double oldBalance = deposit;
//        double newBalance = 0;
//        int year = 0;
//        System.out.println("Please enter the number of years: ");
//        int years = input.nextInt();
//
//        for(int i = 0; i < years; i++){
//            newBalance = oldBalance + oldBalance * 0.05;
//            oldBalance = newBalance;
//            System.out.println("Year " + (i+1) + ": $" + newBalance);
//        }
        
        //Problem 9

//        int num = (int)(Math.random()*(50));
//
//        if(num % 3 == 0){
//            if(num % 5 == 0){
//                System.out.println("FizzBuzz " + num);
//            }else{
//                System.out.println("Fizz " + num);
//            }
//        } else if (num % 5 == 0) {
//            System.out.println("Buzz " + num);
//        }else{
//            System.out.println( num);
//        }

        //Problem 8
//        double populationNumber = 100000;
//        int controlPopulationNumber = 200_000;
//        double growthRate = 0.05;
//        int neededYear = 0;
//        while(populationNumber < controlPopulationNumber){
//            neededYear++;
//            populationNumber += populationNumber*growthRate;
//            System.out.println("Year " + neededYear + ": $" + populationNumber);
//
//        }
//
//        System.out.println("Needed years: " + neededYear);

        //Problem 7
//        Scanner input = new Scanner(System.in);
//
//        int pin = 2343;
//        System.out.println("Please enter the pin: ");
//        int numberOfAttempts = 3;
//
//        while(numberOfAttempts != 0){
//            int userInput = input.nextInt();
//            input.nextLine();
//
//            if(pin != userInput){
//                numberOfAttempts--;
//                System.out.println("Wrong pin! Please try again. You have " + numberOfAttempts + " attemts left");
//            }
//            else{
//                System.out.println("You have logged IN!");
//                numberOfAttempts = 0;
//            }
//        }

// Problem 6
//        Scanner input = new Scanner(System.in);
//
//        System.out.println("Enter the package weight: ");
//        double weight = input.nextDouble();
//
//        if(weight <= 2){
//            System.out.printf("Shipping cost: $ %.2f", 5 );
//        } else if (weight <= 10) {
//            System.out.printf("Shipping cost: $ %.2f", 10 );
//        }else{
//            double price = 10 + (weight - 10) * 2;
//            System.out.printf("SHIPPING COST: $ %.2f", price);
//        }

//Problem 5
//        Scanner input = new Scanner(System.in);
//
//        System.out.println("enter year: ");
//        int year = input.nextInt();
//
//        if((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)){
//            System.out.println("Leap year!");
//        } else {
//            System.out.println("Not a leap year");
//        }

//Problem 4
//        Scanner input = new Scanner(System.in);
//
//        System.out.println("Please enter your age: ");
//        int age = input.nextInt();
//
//        if(age < 0){
//            System.out.println("Invalid age");
//        } else if (age < 12) {
//            System.out.println("Ticket Price: 7$");
//        } else if (age < 18) {
//            System.out.println("Ticket Price: $10");
//        } else if (age < 65) {
//            System.out.println("Ticket Price: $15");
//        }else{
//            System.out.println("Ticket Price: $10");
//        }

//Problem 3
//        Scanner input = new Scanner(System.in);
//        System.out.println("Enter seconds: ");
//        int seconds = input.nextInt();
//
//
//        int hours = seconds / 3600;
//        int minutes = (seconds - hours*3600)/60;
//        int remainingSeconds = seconds - hours * 3600 - minutes * 60;
//
//        System.out.println("Hours: " + hours + " Minutes: " + minutes + " Seconds: " + remainingSeconds);



//Problem 2
//        double distance = 570;
//        double fuelConsuming = 8.5;
//        double price_fuel = 12500;
//
//        double consumedFuel = distance / fuelConsuming;
//        double totalPrice = consumedFuel * price_fuel;
//
//        System.out.println("Total Expense: " + (int)(totalPrice / 1000) + "," + (int)(totalPrice % 100) + " UZS");



//Problem 1
//        Scanner input = new Scanner(System.in);
//
//        double price_one = 4.50;
//        double price_two = 3.0;
//
//        System.out.println("Cappiccinos count? : ");
//        int countOne = input.nextInt();
//
//        System.out.println("Muffins count ? : ");
//        int countTwo = input.nextInt();
//
//        double subtotal  = countOne * price_one + countTwo * price_two;
//
//        double grandTotal = subtotal + subtotal * 0.08 + 5.0;
//
//        System.out.printf("Grand total: %.2f", grandTotal);

    }
}
