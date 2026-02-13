package lambdaexpression;

import java.util.ArrayList;
import java.util.List;

public class SortByName{
    public static void main(String[] args) {
        List<String> countryList=new ArrayList<>();
        countryList.add("India");
        countryList.add("Japan");
        countryList.add("Korea");
        countryList.add("Bangladesh");
        countryList.add("Nepal");
        countryList.add("Bhutan");
        countryList.add("France");
        countryList.add("Spain");
        countryList.add("Sri Lanka");

        countryList.stream()
                .sorted()
                .map(p->p.toUpperCase())
                .forEach(p-> System.out.println(p));
    }
}
