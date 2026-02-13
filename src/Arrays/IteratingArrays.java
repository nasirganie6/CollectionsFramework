package Arrays;
/*Here in this program we are going to use for each loop to iterate over the contents
 * eg array of object, strings, numbers etc*/
public class IteratingArrays {
    public static void main() {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8};
        int sum = 0;
        for (int num : numbers) {
            sum = sum + num;
        }
        System.out.println("this is the sum  :" + sum);

        int sum2 = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum2 = sum2 + numbers[i];
        }
        System.out.println("this is the sum using normal for loop :" + sum2);


        //similarly we can find the smallest and greatest number in the array using loops
        int min= Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for (int num : numbers) {

            if(num<min){
                min=num;
            }
            if(num>max){
                max=num;
            }
        }
        System.out.println("this is the smallest number :"+min);
        System.out.println("this is the greatest number :"+max);
    }
}
