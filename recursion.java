public class recursion {

    static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        return n * factorial(n - 1);

    }

    static int fibonacci(int n) {

        if (n == 0) return 0;   // or we can use   if(n==1 || n==2){
        if (n == 1) return 1;   //          return n-1 ;
        // }

        return fibonacci(n - 1) + fibonacci(n - 2);

    }


    static void patternRec(int n) {

        if (n > 0) {
            patternRec(n-1);
            for (int i = 0; i < n; i++) {

                System.out.print("*");

            }
            System.out.println();
        }

    }

    public static void main(String[] args) {

        int x = 5;

        //  System.out.println(factorial(x));

//        for (int i = 0; i < x; i++) {
//            System.out.println(fibonacci(i) + "");
//
//        }

        patternRec(4);

    }
}
