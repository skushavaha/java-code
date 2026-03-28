import java.util.Scanner;

class myEmployee {
    private int id;
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String n) {
       this.name = n;

    }

    public void setId(int i) {
        this.id = i;
    }

    public int getId() {
        return id;
    }

}


public class access_mod {
    public static void main(String[] args) {

        myEmployee cl = new myEmployee();

        Scanner ino = new Scanner(System.in);
        System.out.print("enter your name : ");
        String na = ino.nextLine();
        System.out.print("enter your id : ");
        int ID = ino.nextInt();

        cl.setName(na);
        cl.setId(ID);

        System.out.println(cl.getId());
        System.out.println(cl.getName());

    }
}
