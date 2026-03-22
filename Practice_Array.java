public class Practice_Array {
    public static void main(String[] args) {

        // practice 1 :

//        float [] num = {20.6f,30.9f,40.8f,50.1f,60.4f};
//        float sum = 0;

        // using for each

//        for(float element : num){
//            sum += element;
//        }
//        System.out.println(sum);


        // practice 2 :

//        float [] num = {20.6f,30.9f,40.8f,50.1f,60.4f};
//        float has = 20.6f;
//        boolean isNumber = false;
//
//        for(float element : num){
//            if (element == has) {
//                isNumber = true;
//                break;
//            }
//        }
//        if (isNumber) {
//            System.out.println("number has");
//        }
//        else {
//            System.out.println("number is not");
//        }

        // practice 3 :

//        float [] num = {20.6f,30.9f,40.8f,50.1f,60.4f};
//        float sum = 0;
//
//        for(float element : num){
//            sum += element;
//        }
//        System.out.println("average is = " + sum/ num.length);

         // practice 4 :

//        int [][] mrt1 = { {1 ,2 ,3} , {4, 5, 6} };
//        int [][] mrt2 = { {11 ,12 ,13} , {14, 15, 16} };
//        int [][] result = { {0 ,0 ,0} , {0, 0, 0} };
//
//        for (int i = 0; i < mrt1.length; i++) {
//            for (int j = 0; j < mrt1[i].length; j++) {
//                System.out.format("setting value for   i=%d and j=%d\n",i,j);
//               result[i][j] = mrt1[i][j] + mrt2[i][j];
//            }
//
//        }
//
//        // print the sum of 2D array
//
//        for (int i = 0; i < mrt1.length; i++) {
//            for (int j = 0; j < mrt1[i].length; j++) {
//                System.out.print(result[i][j] + " ");
//                result[i][j] = mrt1[i][j] + mrt2[i][j];
//            }
//            System.out.println();
//        }

        // practice 5 -- this is important

//        int []arr = {1,2,3,4,5,6};
//        int l = arr.length;
//        int n = Math.floorDiv(l, 2);
//        int temp;
//
//
//        for (int i = 0; i <n; i++) {
//          // swap a[i] to a[l-i-1]
//
//            temp = arr[i];
//            arr[i] = arr[l-i-1];
//            arr[l-i-1] = temp;
//
//        }
//        for(int element : arr){
//            System.out.print(element + "");
//        }

        // practice 6 -- this is also important find maximum

//        int []arr = {5,10,30,4,15};
//        int largest = arr[0];
//
//        for (int i = 0; i < arr.length; i++) {
//
//            if (largest < arr[i]){
//                largest = arr[i];
//            }
//
//        }
//        System.out.println(largest);

        // practice 7 -- this is also important find minimum

//        int []arr = {5,10,30,14,15};
//        int minimun = arr[0];
//
//        for (int i = 0; i < arr.length; i++) {
//
//            if (minimun > arr[i]){
//                minimun = arr[i];
//            }
//
//        }
//        System.out.println(minimun);

        // practice 8 -- this is also important  sorted or not


        int [] arr = {5,10,11,14,15};
        boolean isSorted = true;

        for (int i = 0; i < arr.length-1; i++) {
            if(arr[i] > arr[i+1]){
                isSorted = false;
                break;
            }

        }
        if(isSorted){
            System.out.println("array is sorted");
        }else {
            System.out.println("array is not sorted");
        }

    }
}
