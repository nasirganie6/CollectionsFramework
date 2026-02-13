package JavaQuestions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class LearnComparatorAndComparable implements Comparator<Animal> {
    public static void main(String[] args) {
        List<Animal> animals = new ArrayList<>();
        Animal a1= new Animal("Bush",12,88);
        Animal a2= new Animal("tommy",9,77);
        Animal a3= new Animal("Addy",12,66);
        Animal a4= new Animal("joe",6,55);
        Animal a5= new Animal("camo",12,44);
        Animal a6= new Animal("tao",3,33);
        animals.add(a1);
        animals.add(a2);
        animals.add(a3);
        animals.add(a4);
        animals.add(a5);
        animals.add(a6);
        System.out.println(animals);
        Collections.sort(animals);
        System.out.println(animals);
      //  Collections.sort(animals, new LearnComparatorAndComparable());
     //   System.out.println(animals);
        Collections.sort(animals,(o1,o2)->o1.name.compareTo(o2.name));
        System.out.println(animals);
    }

    @Override
    public int compare(Animal o1, Animal o2) {
        return Integer.compare(o1.weight,o2.weight);
    }
}
