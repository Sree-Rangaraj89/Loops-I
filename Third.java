import java.util.Scanner;
public class Third {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        String marks = scn.next();
        switch(marks){
        case "A+" :
            System.out.println("EXCELLENT");
            break;
        
        case "A" :
            System.out.println("VERY GOOD");
            break;

        case "B" :
            System.out.println("GOOD");
            break;

        case "C" :
            System.out.println("WORK HARD");
            break;
        }
    }
}