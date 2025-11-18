package Arrays;

import java.util.Arrays;

public class MissingNumber {
    public static void main(String[] args) {
        int[] arr = {1,2,4,5};

        int missing = findMissingBruteForce(arr, 5);
        System.out.println("Missing Number By Brute Force: "+missing);

        int missingBySort = findMissingBySort(arr, 5);
        System.out.println("Missing Number By Sort: "+missingBySort);

        int missingBySum = findMissingBySum(arr, 5);
        System.out.println("Missing number by sum : "+missingBySum);

        int missingByXor = findMissingByXor(arr, 5);
        System.out.println("Missing number by XOR: "+missingByXor);


    }

    static int findMissingBruteForce(int[] arr, int N){
        for(int num = 1; num<=N; num++){
            boolean found = false;
            for(int i =0; i < arr.length; i++){
                if(arr[i] == num){
                    found = true;
                    break;
                }
            }
            if(!found) return num;
        }
        return -1;
    }

    static int findMissingBySort(int[] arr , int N){
        Arrays.sort(arr);

        for(int i = 0; i < arr.length; i++){
            if(arr[i] != i+1){
                return i+1;
            }
        }
        return N;
    }

    static int findMissingBySum(int[] arr , int N){
        int expectedSum = (N * (N+1)) / 2;
        int actualSum = 0;

        for(int i : arr){
            actualSum += i ;
        }
        return expectedSum - actualSum;
    }

    static int findMissingByXor(int[] arr, int N){
        int xor1 = 0;
        int xor2 = 0;

        for(int i = 1; i <= N; i++ ){
            xor1 = xor1 ^ i;
        }

        for(int num : arr){
            xor2 = xor2 ^ num;
        }

        return xor1 ^ xor2;

    }


}
