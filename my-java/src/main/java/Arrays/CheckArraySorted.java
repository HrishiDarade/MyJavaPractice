package Arrays;

import java.util.Arrays;

public class CheckArraySorted {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        checkBySort(arr);

        boolean isSorted = checkByComparing(arr);
        if(isSorted){
            System.out.println("The array is sorted");
        }
        else {
            System.out.println("not sorted");
        }

    }

    static void checkBySort(int[] arr){
        int[] sortedArray = arr.clone();
        Arrays.sort(sortedArray);

        if(Arrays.equals(arr,  sortedArray)){
            System.out.println("The array is sorted : "+ Arrays.toString(arr));
        }
        else {
            System.out.println("Array is not sorted");
        }
    }

    static boolean checkByComparing(int[] arr){
        for(int i = 1; i< arr.length; i++){
            if(arr[i] < arr[i-1]){
                return false;
            }
        }
        return true;
    }
}
