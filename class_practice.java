
class employe{
    String name ;
    int salary;

    public int  returSalary(){
        return salary;

    }

    public String  getName(){
        return name;

    }

    public void setName(String na){
         name = na;

    }

}


public class class_practice {
    public static void main(String[] args) {

        employe  sa = new employe();

        sa.salary = 1000;

        sa.setName("sagar");
        System.out.println(sa.getName());
        System.out.println(sa.returSalary());


    }
}
