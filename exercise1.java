import java.util.Scanner;

public class exercise1 {
    public static void main(String[] args) {
        System.out.println("enter your mark in range of 0 to 100");

        Scanner marks = new Scanner(System.in);
        System.out.print("enter a marks of maths : ");
        int math = marks.nextInt();

        System.out.print("enter a marks of science : ");
        int sci = marks.nextInt();

        System.out.print("enter a marks of eng : ");
        int eng = marks.nextInt();

        int total = math + sci + eng ;
        int per = total/3;

        System.out.println("percentage is  : "+per);
    }
}
