package lambdaexpression;
@FunctionalInterface
 interface Test{
     void show();

}

/*
class Impl implements Test{

    @Override
    public void show() {
        System.out.println("hello there i am inside show");
    }
}
*/


public class LearnLambdaExpression {
    public static void main(String[] args) {
        Test impl= () ->System.out.println("hello this is the anonymous inner implementation of the method of interface");
        impl.show();
    }
}
