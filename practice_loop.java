public class practice_loop {
    public static void main(String[] args) {


       // practice - 1 :  pattern


//        int n = 5;
//
//        for (int i = n; i >= 1; i--) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }


        // practice - 2 :  sum of even number using while loop


//        int i = 1 , sum = 0;
//        while (i<=10){
//
//            if (i % 2 != 0) {
//                i++;                              // for even (2*i)
//                continue;                        // for odd (2*i+1)
//            }
//            System.out.println(i);
//            sum += i;
//            i++;
//        }
//        System.out.println(sum);


        // practice - 3 :  table


        int table = 0 , sum = 0;
        int n = 10;

        for (int i = 1; i <= 10; i++) {
            table =  (i * n);
            sum += table  ;
            System.out.println(sum);

        System.out.printf(" %d X %d = %d\n",n , i ,table);
        }
        System.out.println(sum);

        // practice - 3 :  factorial


//        int fact = 1 , n = 5;
//
//        for (int i = n; i >= 1; i--) {
//            fact *= i ;
//            System.out.printf("%d X %d\n",i,i-1);
//        }
//        System.out.println(fact);

    }
}
