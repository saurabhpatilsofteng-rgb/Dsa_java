package Dsa.array;

import java.util.Arrays;

import java.util.Collections;

public class arrau_1 {

    //find maximum in array
    public static int findMax(int[] arr){

        int max = arr[0];

        for(int i =1; i < arr.length; i++){
            if(arr[i]> max){
                max = arr[i];
            }
        }



        return max;
    }


    //Moves all zeros to end
    public static void moveZero(int[] arr){
        int j = 0;  //postion for next non-zero element
        for(int i = 0; i < arr.length; i++){
            if(arr[i] != 0){
                int temp = arr[i]; //swapping
                arr[i] = arr[j];
                arr[j] = temp;
                j++;

              
            }
        }

        System.out.println("the array after moving all zeros to the end is:" + Arrays.toString(arr)); //toString converts array to string
    }


    //reverse an array 

    public static void reverseArray(int[] arr){
        int left = 0; //left pointer
        int right = arr.length - 1; //right pointer

        while(left < right){
            int temp = arr[left] - 1;
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        System.out.println("the reversed array is:" + Arrays.toString(arr));
    }


    //rotate array (right rotate by k)

  public static void rotate(int[] arr, int k) {
    int n = arr.length;
    k = k % n; 

    //example 

    reversePart(arr, 0, n - 1);
    reversePart(arr, 0, k - 1);
    reversePart(arr, k, n - 1);
}

private static void reversePart(int[] arr, int start, int end) {
    while (start < end) {
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
        start++;
        end--;
    }

    System.out.println("the rotated array is:" + Arrays.toString(arr));
}
//explain me above with example
// arr = [1,2,3,4,5,6] and k = 2 k = k % n k = 2%6 = 2
//means we want to rotate the array to the right by 2 positions
// so we first reverse the whole array [6,5,4,3,2,1]
// then we reverse the first k elements [5,6,4,3,2,1]
// then we reverse the remaining elements [5,6,1,2,3,4]




    public static void main(String[] args){

          int[] arr = {2, 0, 5, 0, 8, 1};

          moveZero(arr);

          reverseArray(arr);

          rotate(arr, 2);

          findMax(arr);



      

        

    }

    
}
