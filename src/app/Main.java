package app;
import java.lang.reflect.Method;
import java.util.Arrays;
import app.annotation.Author;
import app.annotation.MethodInfo;

public class Main {
    public static void main(String[] args) {
        int[] testArray = {5, 3, 8, 1, 9, 2};
        ArrayUtils utils = new ArrayUtils();

        int max = utils.findMax(testArray);
        int min = utils.findMin(testArray);
        int sum = utils.sumArray(testArray);
        int[] reversed = utils.reverseArray(testArray);
        int[] toSort = testArray.clone();
        utils.sortArray(toSort);

        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
        System.out.println("Sum: " + sum);
        System.out.println("Reversed: " + Arrays.toString(reversed));
        System.out.println("Sorted: " + Arrays.toString(toSort));
        System.out.println();

        Method[] methods = ArrayUtils.class.getDeclaredMethods();

        for (Method method : methods) {
            MethodInfo info = method.getAnnotation(MethodInfo.class);
            Author author = method.getAnnotation(Author.class);

            System.out.println("Method: " + method.getName());

            if (info != null) {
                System.out.println("Return type: " + info.returnType());
                System.out.println("Description: " + info.description());
            }

            if (author != null) {
                System.out.println("Author: " + author.firstName() + " " + author.lastName());
            }

            System.out.println();
        }
    }
}
