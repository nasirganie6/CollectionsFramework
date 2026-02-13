package Generics;

public class MainGeneric {
    public static void main(String[] args) {
        GenericsClass<Integer,String> genericsClass=new GenericsClass<>(22,"nasir");
        System.out.println(genericsClass.getId(99));
        getName("Hameed");
        MainGeneric obj= new MainGeneric();

       String response=  obj.getData("Nasir Rashid");
       Integer resp=obj.getDataBounded(25);
    }
// this is the example of a generic method, even though the class is not generic but we can
    //still have a method that is generic
    public static <E> void getName(E name){
        System.out.println("this is the name :"+name);
    }
    public <F> F getData(F data){
        System.out.println(" this is the data"+ data);
        return data;
    }

    public <F> F getDataBounded(F data){
        System.out.println(" this is the data"+ data);
        return data;
    }
}
