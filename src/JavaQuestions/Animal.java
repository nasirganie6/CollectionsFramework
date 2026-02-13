package JavaQuestions;

public class Animal implements Comparable<Animal> {
     String name;
     int age;
     int weight;

    public Animal( String name, int age, int weight) {
        this.age=age;
        this.name=name;
        this.weight=weight;

    }

    @Override
    public String toString() {
        return "Animal{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", weight=" + weight +
                '}'+"\n";
    }


    @Override
    public int compareTo(Animal o) {
        if(this.age==o.age){
            return this.name.compareTo(o.name);
        }else{
        return this.age-o.age;}
    }
}
