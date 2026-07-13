package app;

import app.annotation.Author;
import app.annotation.MethodInfo;

import java.util.Arrays;

public class ArrayUtils {

    @MethodInfo(
            name = "sortArray",
            returnType = "void",
            description = "Sorts an array of integers in ascending order"
    )
    @Author(firstName = "Mykyta", lastName = "Firsov")
    public void sortArray(int[] array) {
        Arrays.sort(array);
    }

    @MethodInfo(
            name = "findMax",
            returnType = "int",
            description = "Finds the maximum element in the array"
    )
    @Author(firstName = "Mykyta", lastName = "Firsov")
    public int findMax(int[] array) {
        int max = array[0];
        for (int value:array) {
            if(max < value){
                max = value;
            }
        }
        return max;
    }

    public int findMin(int[] array) {
        int min = array[0];
        for (int value : array) {
            if (min > value) {
                min = value;
            }
        }
        return min;
    }
    @MethodInfo(
            name = "sumArray",
            returnType = "int",
            description = "Computes the sum of all elements in the array"
    )
    @Author(firstName = "Mykyta", lastName = "Firsov")
        public int sumArray(int[] array){
            int sum = 0;
            for(int value : array){
                sum+= value;
            }
            return sum;
        }
    @MethodInfo(
            name = "reverseArray",
            returnType = "int[]",
            description = "Returns the array in reverse order"
    )
    @Author(firstName = "Mykyta", lastName = "Firsov")
        public int[] reverseArray(int[] array){
        int[] result = new int[array.length];
            for (int i = 0; i < array.length; i++) {
                result[i] = array[array.length - 1 - i];

            }
            return result;
        }
}


