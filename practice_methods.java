public class practice_methods {


    static void tableP(int n) {
        int table = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d X %d = %d \n", n, i, n * i);
        }
    }

    static int natural(int n){

        if (n==1){
            return 1;
        }

        return n + natural(n-1);

    }

    public static void main(String[] args) {

        //  tableP(5);

        System.out.println(natural(5));

    }
}
