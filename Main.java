import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scn = new.Scanner(System.in);
        int number;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        char choice;
        do
        { 
            System.out.println("Enter the number");
            number = scn.nextInt();

            if(number > max)
            {
                max = number;
            }
            if(number < min)
            { 
                max = number;
            }
            System.out.println("Do you want to countinue y/n?");
            choice = scn.next().charAt(0);
            
        }
    }
}