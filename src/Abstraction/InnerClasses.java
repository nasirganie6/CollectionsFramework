package Abstraction;

public class InnerClasses {
    public class Toy{
        public void showToy(){
            System.out.println("here is the toy");
        }
    }

    public static void main(String[] args) {
       // Toy toy= new Toy(); this instance creation will not work as the nested class is not static
        /*to make it work we first need to create an instace of parent class and then we can create an
        * instance of the child class*/
        Toy toy= new InnerClasses().new Toy();
        toy.showToy();
        /*Or we can also do it this way*/
        InnerClasses toy2= new InnerClasses();
        Toy t= toy2.new Toy();
        t.showToy();
    }
}
