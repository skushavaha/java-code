public class Array {
    public static void main(String[] args) {
        int []marks = new int[2];
        marks[0] = 85;
        marks[1] = 25;
     //   System.out.println(marks[1]);

        int []num = {100,20,30,40,50};
       // System.out.println(num[2]);

        //System.out.println(num.length);


        // print arr using for loop

//        for (int i = 0; i < num.length; i++) {
//            System.out.println(num[i]);
//        }

        // for each loop

        for (int element : num){
            System.out.println(element);
        }


    }
}
