package Dsa.array;

public class arrau_1 {

    //find max in array
    public static int max(int arr[]){
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }

        }
        return max;
    }


    public static void main(String[] args){
        int arr[] = {1,2,3,4,5};
        System.out.println("the max number in the array is: " + max(arr));

        

    }

    
}
