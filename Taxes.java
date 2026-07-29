import java.util.Scanner; 
public class Taxes{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        
        //gets input from user
        double inputTax = input(in);
        
        //gets income bracket
        bracket(inputTax);
        
        //gets fed tax owed
        double num2 = taxOne(inputTax);
        
        //prints statements for taxes owed
        output(num2);
        
        //close scanner
        in.close();
    }  
    
    public static double input(Scanner in) {
        //takes the input of income and saves as income
        System.out.println("Enter your yearly income:");
        double taxes = in.nextDouble();
    
        //returns result of the input
        return taxes;
    }
    
    public static double bracket(double taxBrack) {
        //Determines the tax bracket provides print statement
        if (taxBrack <= 50000) {
        System.out.println("\nIncome Bracket 1");
        } else if (taxBrack <= 99999){
        System.out.println("\nIncome Bracket 2");
        } else if (taxBrack >= 100000){
        System.out.println("\nIncome Bracket 3");
        }
        //returns reults of taxbrack
        return taxBrack;
    }
    
    public static double taxOne(double tax) {
        //Determines Fed taxes owed provides print statement
        double tax1 = ((tax * 0.15) * 100);
        double taxes2 = Math.round(tax1);
        double taxesanswer= taxes2 / 100;
        
        //returns results for taxOne
        return taxesanswer;
    } 
    
    public static void output(double num2){
        //prints out amount owed from user input 
        System.out.println("You owe $" + num2 + " in Federal taxes.");  
    }    
}
