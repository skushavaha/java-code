public class break_and_continue {
    public static void main(String[] args) {
        System.out.println("break and continue using loop ");

//        for (int i = 0; i < 5; i++) {
//
//            if (i == 2) {
//                System.out.println("loop end");
//                break;
//            }
//        }

        for (int i = 0; i < 5; i++) {

            if (i==2) {
                continue;
            }
            System.out.println(i + " : loop keep going");
        }


    }
}
