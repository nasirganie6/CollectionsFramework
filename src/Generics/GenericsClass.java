package Generics;
/*this is an example of Generic class*/
public class GenericsClass<T,E> {
    T id;
    E name;
    GenericsClass(T id, E name){
        this.id=id;
        this.name=name;
    }

    T getId(T id){
        return id;
    }

}
