public class java_methods {

    static int logic(int a , int b){
        int z;

        if (a > b) {
            z = a + b ;
        }else {
            z = a * b ;
        }
            return z;
    }

    static void massage(){
        System.out.println("hello");
    }

    static int sum(int ...arr){
        // return as [] arr

        int result = 0;
        for(int element : arr){
            result += element;
        }
        return result;

    }

    public static void main(String[] args) {

       // System.out.println(logic(15,10));

        //massage();

        System.out.println(sum(5,1,2,3,4));

    }
}
