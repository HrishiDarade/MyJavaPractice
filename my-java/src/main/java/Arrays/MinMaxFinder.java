package Arrays;
import java.util.Arrays;

public class MinMaxFinder {
    public static void main(String[] args) {
        int[] arr = {12,3,4,53,2,20};
        findMinMax(arr);
        findMaxMinUsingSort(arr);

    }

    static void findMinMax(int[] arr){

        if(arr == null || arr.length == 0){
            System.out.println("Array is empty");
            return;
        }

        int min = arr[0];
        int max = arr[0];

        for(int i =0; i<arr.length; i++){
            if(arr[i]>max){
                max= arr[i];
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("Minimum element: " + min );
        System.out.println("Maximum element: " + max );
    }

    static void findMaxMinUsingSort(int[] arr){
        Arrays.sort(arr);

        int n = arr[arr.length-1];
        System.out.println("Maximum using sort: "+n);

        int m = arr[0];
        System.out.println("Minimum using sort: "+m);
    }



}
