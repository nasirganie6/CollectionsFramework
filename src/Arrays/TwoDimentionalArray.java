package Arrays;

public class TwoDimentionalArray {
    static void main() {
        /*the two dimentional array as the name suggensts, will have both rows and columns
         * where we need to mention both rows and columns while initializing the array */

        int marks [][]=new int[3][3];
        //now there are two ways we can initilize this array after the decleration is done

        //first way
        marks[0][0]=71;
        marks[0][1]=81;
        marks[0][2]=41;

        marks[1][0]=61;
        marks[1][1]=91;
        marks[1][2]=31;

        marks[2][0]=61;
        marks[2][1]=91;
        marks[2][2]=31;

        //second method is to initializing at the time of decleration

        int patients[][]={
                {1,2,3},
                {4,5,6},
                {7,9,7}
        };
        System.out.println(patients[2][1]);
        System.out.println(patients[0][0]);
        System.out.println(marks[2][2]);
    }
}
