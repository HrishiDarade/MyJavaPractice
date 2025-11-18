package Arrays;

public class ReverseArray {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        String[] words = {"hello", "word"};

        int[] reversedArr2 = reverseUsingTempArray(arr);

        for (int j : reversedArr2) {
            System.out.print(j + " ");
        }

        System.out.println();


        twoPointer(words);
        for (String j : words) {
            System.out.print(j + " ");
        }

        System.out.println();

        recursiveMethod(arr, 0, arr.length-1);
        for(int num : arr){
            System.out.print(num + " ");
        }


    }

    static int[] reverseUsingTempArray(int[] arr){
        int n = arr.length;
        int[] temp = new int[n];

        for(int i = 0; i<n; i++){
            temp[i] = arr[n - i -1];
        }
        return temp;
    }

    static void twoPointer(String[] arr){
        int low = 0;
        int high = arr.length - 1;

        while(low<high){
            String temp = arr[low];
            arr[low] = arr[high];
            arr[high] = temp;

            low++;
            high--;
        }
    }

    static void recursiveMethod(int[] arr , int start, int end){
        if(start >= end) return;

        System.out.println("swapping"+arr[start]+ "and"+arr[end]);

        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

        recursiveMethod(arr, start+1, end-1);
    }

}
