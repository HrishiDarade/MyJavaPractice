package Arrays;

import io.cucumber.java.eo.Se;

import java.util.Arrays;

public class SecondLargestElement {
    public static void main(String[] args) {
        int[] arr = {11,22,4,5,32,42,44,55,67,89,3,44};

        bySort(arr);
        System.out.println(bySort2(arr));
        secondLargestEfficient(arr);

    }

    static void bySort(int[] arr){
        Arrays.sort(arr);

        int secondLargest = arr[arr.length-2];
        System.out.println("By using sort: "+secondLargest);
    }

    static int bySort2(int[] arr){
        Arrays.sort(arr);
        int n = arr.length;

        for(int i = n-2; i>=0; i--){
            if(arr[i] != arr[n-1]){
                return arr[i];
            }
        }
        return Integer.MAX_VALUE;
    }

    static void secondLargestEfficient(int[] arr){

        if(arr.length <2){
            System.out.println(Integer.MAX_VALUE);
        }

        int largest = 0;
        int secondLargest = 0;

        for(int num : arr){
            if(num > largest){
                secondLargest = largest;
                largest = num;
            }
            else if (num > secondLargest && num != largest){
                secondLargest = num;
            }
        }
        System.out.println(secondLargest);
    }



}
