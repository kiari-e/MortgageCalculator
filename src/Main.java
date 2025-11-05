//import java.util.Arrays;
import java.text.NumberFormat;
import java.util.Scanner;

public class Main{

    public static void main(String[] args) {

        //ARRAYS - store a list of objects
//        int[] numbers = {2, 3, 5, 1, 4};
//        Arrays.sort(numbers); //sort method to sort numbers from smallest to largest
//        System.out.println(Arrays.toString(numbers)); //printing the sorted numbers when program is run

        //2-dimensional array
//        int [] [] numbers = {{1,2,3}, {4,5,6} }; //2*3 matrix
//        numbers [0][0] = 1;
//        System.out.println(Arrays.deepToString(numbers));

        //CONSTANTS
//        final float PI = 3.14F; //Use capital letters to declare constants
//        PI = 1;//PI is declared as a constants and cannot be changed

        //ARITHMETIC EXPRESSIONS
//        double result = (double)10 / (double)3; //division
//        System.out.println(result);

        //Increment
//        int x = 1;
//        x++; //increment by (X value)
//
//        int y = x++;//postfix
//        int y = ++x;//prefix = both x and y wil be 2
//        System.out.println(x);
//        System.out.println(y);

        //Order of Operations - BODMAS
//        int x = 10 + 3 * 2; //BODMAS = 16
//        int x = (10 + 3) * 2; //BODMAS = 16
//        System.out.println(x);

        //Implicit Casting
        //byte > short > int > long > float > double
//        short x = 1;
//        int y = x + 2;
//        System.out.println(y);

//        double x = 1.1;
//        double y = x + 2;
//        System.out.println(y);

        //Explicit Casting
        //byte > short > int > long > float > double
//        double x = 1.1;
//        double y = (int)x + 2;
//        System.out.println(y);

//            String x = "1";
//            int y = Integer.parseInt(x) + 2; //converting string to integer
//            System.out.println(y);

        //Math Class
//        int result = Math.round(1.1F);
//        System.out.println(result);

//        int result = Math.ceil(1.1F); //smallest integer that is greater than or equal to the number
//        System.out.println(result);
//
//         int result = Math.floor(1.1F); // largest integer that is smaller or equal to the number
//         System.out.println(result);

//        double result = Math.round(Math.random() * 100); //random number between 0 - 100 rounded off to a whole number
//        System.out.println(result);

        //FORMATTING NUMBERS
//        NumberFormat currency = NumberFormat.getCurrencyInstance(); //formatting numbers as currencies
//        String result = currency.format(1234567.891);
//        System.out.println(result);

//        String result = NumberFormat.getPercentInstance().format(0.1); //formatting numbers as percentage
//        System.out.println(result);

        //READING INPUT
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Age: ");
//        byte age = scanner.nextByte();
//        System.out.println("You are" + age);

        //reading string
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("Name: ");
//        String name = scanner.nextLine().trim();
//        System.out.println("You are " + name);


        //MORTGAGE CALCULATOR
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("=== Simple Mortgage Calculator ===");
//
//        // Get user input
//        System.out.print("Enter the loan amount: ");
//        double principal = scanner.nextDouble();
//
//        System.out.print("Enter the annual interest rate (in %): ");
//        double interestRate = scanner.nextDouble();
//
//        System.out.print("Enter the loan term (in years): ");
//        int years = scanner.nextInt();
//
//        // Basic estimation
//        double totalInterest = principal * (interestRate / 100) * years;
//        double totalPayment = principal + totalInterest;
//        double monthlyPayment = totalPayment / (years * 12);
//
//        // Display results
//        System.out.println("----------------------------");
//        System.out.println("Loan Amount: " + principal);
//        System.out.println("Interest Rate: " + interestRate + "%");
//        System.out.println("Loan Term: " + years + " years");
//        System.out.println("Estimated Monthly Payment: " + monthlyPayment);
//        System.out.println("Estimated Total Payment: " + totalPayment);
//        System.out.println("----------------------------");

                               //AFTERNOON DELIVERABLES
        //OPERATORS

        //Comparison Operators
//        int x = 1;
//        int y = 1;
//        System.out.println(x == y); //true
//        System.out.println(x != y); //not equal to
//        System.out.println(x <= y); //less than or equal to

        //Logical Operators

        //AND Operator
//        int temperature = 22;
//        boolean isWarm = temperature > 20 && temperature < 30;
//        System.out.println(isWarm);
//
//        //OR operator
//        boolean hasHighIncome = true;
//        boolean hasGoodCredit =  true;
//        boolean isEligible = hasHighIncome || hasGoodCredit;
//        System.out.println(isEligible);

        //NOT Operator
//        boolean hasHighIncome = false;
//        boolean hasGoodCredit =  true;
//        boolean hasCriminalRecord = false;
//        boolean isEligible = hasHighIncome || hasGoodCredit && !hasCriminalRecord;
//        System.out.println(isEligible);

        //IF STATEMENTS
//        int temperature = 36;
//        if(temperature > 30){
//            System.out.println("It is a hot day");
//        }
//        else if(temperature > 20){
//            System.out.println("Its a beautiful day");
//        }
//        else{
//            System.out.println("Cold day");
//        }

        //Simplifying If statements
//        int income = 120_000;
//        boolean hasHighIncome = (income > 100_000);
//        System.out.println(hasHighIncome);

        //Ternary Operator
//        int income = 120_000;
//        String className = income > 100_000 ? "First" : "Economy";
//
//        //Switch Statements
//        String role = "admin";
//
//        switch (role){
//            case "admin":
//                System.out.println("You are an admin");
//                break;
//            case "moderator":
//                System.out.println("You are a moderator");
//                break;
//            default:
//                System.out.println("You are a guest");
//        }

        //Fizz Project
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("Number: ");
//        int number = scanner.nextInt();
//
//        if (number % 5 == 0 && number % 3 == 0) {
//            System.out.println("FizzBuzz");
//        }
//        else if (number % 5 == 0) {
//            System.out.println("Fizz");
//        }
//        else if (number % 3 == 0){
//            System.out.println("Buzz");
//        }
//        else {
//            System.out.println(number);
//        }

        //For Loops
//        for (int i = 0; i < 5; i++) {
//            System.out.println("Hello World");
//        }

//        for (int i = 5; i > 0; i--) {
//            System.out.println("Hello World" + i);
//        }

        //While Loops
//        int i = 0;
//        while (i > 0) {
//            System.out.println("Hello World" + i);
//            i--;
//        }

//        Scanner scanner = new Scanner(System.in);
//        String input = "";
//        while (!input.equals("quit")) {
//            System.out.print("Input: ");
//            input = scanner.next().toLowerCase();
//            if (input.equals("quit")){
//                break;
//            System.out.println(input);}
//
//        }

//        do {
//            System.out.print("Input: ");
//            input = scanner.next().toLowerCase();
//            System.out.println(input);
//        } while (!input.equals("quit"));

//        Scanner scanner = new Scanner(System.in);
//        String input = "";
//        while (!input.equals("quit")) {
//            System.out.print("Input: ");
//            input = scanner.next().toLowerCase();
//            if (input.equals("pass"))
//                continue; //moves control to beginning of loop
//            if (input.equals("quit"))
//                break; //terminates loop
//                System.out.println(input);
//
//
//        }

        //For Each Loop
//        String[] fruits = {"Apple", "Mango", "Orange"};
//        for (String fruit : fruits) {
//            System.out.println(fruit);
//        }

        Scanner scanner = new Scanner(System.in);

        // 1. Get and validate user input
        int principal = 0;
        while (true) {
            System.out.print("Enter the loan amount (between 1,000 and 1,000,000): ");
            principal = scanner.nextInt();

            if (principal >= 1_000 && principal <= 1_000_000)
                break;
            else
                System.out.println("Invalid amount. Please enter a value between 1,000 and 1,000,000.");
        }

        double annualInterestRate = 0;
        while (true) {
            System.out.print("Enter the annual interest rate (between 1% and 30%): ");
            annualInterestRate = scanner.nextDouble();

            if (annualInterestRate >= 1 && annualInterestRate <= 30)
                break;
            else
                System.out.println("Invalid rate. Please enter a value between 1% and 30%.");
        }

        int years = 0;
        while (true) {
            System.out.print("Enter the loan term in years (between 1 and 30): ");
            years = scanner.nextInt();

            if (years >= 1 && years <= 30)
                break;
            else
                System.out.println("Invalid term. Please enter between 1 and 30 years.");
        }

        // 2. Calculate yearly mortgage payment
        final byte PERCENT = 100;

        double yearlyInterestRate = annualInterestRate / PERCENT;
        int numberOfPayments = years;

        double yearlyMortgage = calculateYearlyMortgage(principal, yearlyInterestRate, numberOfPayments);
        String mortgageFormatted = NumberFormat.getCurrencyInstance().format(yearlyMortgage);

        // 3. Display results
        System.out.println();
        System.out.println("===================================");
        System.out.println("        YEARLY MORTGAGE PAYMENT    ");
        System.out.println("===================================");
        System.out.println("Yearly Payment: " + mortgageFormatted);
        System.out.println("===================================");

        scanner.close();
    }

    // Method to calculate yearly mortgage payment
    public static double calculateYearlyMortgage(int principal, double yearlyInterestRate, int numberOfPayments) {
        double numerator = yearlyInterestRate * Math.pow(1 + yearlyInterestRate, numberOfPayments);
        double denominator = Math.pow(1 + yearlyInterestRate, numberOfPayments) - 1;
        return principal * (numerator / denominator);
    }

    }



