import java.util.Scanner;

public class userInput {
    public static void main(String[] args) {
        System.out.println("get the input from the user ");

        Scanner userInput = new Scanner(System.in);
//        System.out.print("enter a number 1 : ");
//        int num1 = userInput.nextInt();
//
//        System.out.print("entre a number 2 : ");
//        int num2 = userInput.nextInt();
//
//        int sum = num2 + num1;
//        System.out.println("your sum is "+sum);

        // boolean num1 = userInput.hasNextInt(); // this line check the user input is int or not and it always stored in boolean
        // System.out.println("your sum is "+num1);

        System.out.print("enter anything you want : ");
//        String str = userInput.next(); // next only print first word
        String str = userInput.nextLine();  // nextline() print whole sentence
        System.out.println(str);

    }
}
