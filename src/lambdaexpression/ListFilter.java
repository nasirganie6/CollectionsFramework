package lambdaexpression;

import java.util.ArrayList;
import java.util.List;

public class ListFilter     {
    public static void main(String[] args) {
        List<String> countryList=new ArrayList<>();
        countryList.add("Karnataka, Bangalore");
        countryList.add("Maharashtra, Pune");
        countryList.add("Karnataka, Hassan");
        countryList.add("TamilNadu, Chennai");
        countryList.add("Karnataka, Udupi");
        countryList.add("Maharashtra, Dolvi");
        countryList.add("Karnataka, Gulbarga");
        countryList.add("TamilNadu, Madurai");

        countryList.stream().filter(c->c.startsWith("Karnataka"))
                .map(p->p.toUpperCase())
                .sorted()
                .forEach(p-> System.out.println(p));

    }
}
