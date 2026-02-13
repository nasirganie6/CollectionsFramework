package lambdaexpression;

@FunctionalInterface
interface TestInterface{
    String func(String str);
}

public class LearLambdasTwo {
    public static void main(String[] args) {
        TestInterface testInterface= new TestInterface() {
            @Override
            public String func(String str) {
                return ("hello there Mr. :"+str);
            }
        };
        System.out.println(testInterface.func("nasir"));

        TestInterface test2=(String str2)->"hello this is me :"+str2;
        System.out.println(test2.func("Aabid"));
        TestInterface test3=(String str3)->{
            String result="";
            for (int i = str3.length()-1; i >= 0 ; i--)
                result += str3.charAt(i);
            return result;
        };
        System.out.println(test3.func("RISAN"));
    }
}

