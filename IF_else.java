import java.util.Scanner;

public class IF_else {
    public static void main(String[] args) {
        System.out.println("if else condition");

        System.out.print("please entre your age :");
        Scanner input = new Scanner(System.in);
        int age = input.nextInt();

        if (age >= 18) {
            System.out.println("eligible");
        }else {
            System.out.println("not eligible");
        }

        // switch

        switch (age){

            case 18 -> System.out.println("eligible");
            default -> System.out.println("not");


        }


    }
}
