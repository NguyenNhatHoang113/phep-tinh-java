import java.util.Scanner;

public class Classoutput {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number:");
        int number = scanner.nextInt();
        System.out.println("number = "+ number);
        scanner.close();
    }
    
}
