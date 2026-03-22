

class employee {
    int id;
    String name ;
    public void print(){
        System.out.println("name is : " + name);
        System.out.println("id is : " + id);
    }
}

public class custom_class {

    public static void main(String[] args) {

        employee cl = new employee(); // here create a object
        employee em = new employee(); // here create a object

        cl.id = 10;
        cl.name = "sagar";

        em.id = 100;
        em.name = "hello";


         cl.print();
         em.print();

//        System.out.println(cl.id);
//        System.out.println(cl.name);


    }
}
