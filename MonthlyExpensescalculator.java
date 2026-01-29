import java.text.NumberFormat;
import java.util.Scanner;

public class MonthlyExpensescalculator {
    public static void main(String[] args) {
        NumberFormat currency = NumberFormat.getCurrencyInstance();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the Month: ");
        String monthName = scanner.nextLine();
        int[] dayWiseExpenses = new int[5];
        System.out.print("Day 1: ");
        dayWiseExpenses[0] = scanner.nextInt();
        System.out.print("Day 2: ");
        dayWiseExpenses[1] = scanner.nextInt();
        System.out.print("Day 3: ");
        dayWiseExpenses[2] = scanner.nextInt();
        System.out.print("Day 4: ");
        dayWiseExpenses[3] = scanner.nextInt();
        System.out.print("Day 5: ");
        dayWiseExpenses[4] = scanner.nextInt();
        int totalExpenses = dayWiseExpenses[0] + dayWiseExpenses[1] + dayWiseExpenses[2] + dayWiseExpenses[3] + dayWiseExpenses[4] ;
        System.out.println("total expenses : " + currency.format(totalExpenses));
        int average = totalExpenses/2;
        System.out.println("The average expenses (In month): " + currency.format(average));
        
    }   
    
}
