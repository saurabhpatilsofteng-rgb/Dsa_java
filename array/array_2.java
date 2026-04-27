package Dsa.array;

public class array_2 {

    //1 find max and min in array
    public static void maxMin(int arr[]){
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];

            }
            if(arr[i] < min){
                min = arr[i];
            }
        }
        System.out.println("the Max number in the array is: " + max);
        System.out.println("the min number in the array is: " + min); 
    } 

    public static void main(String[] args){
        int arr[] = {1,2,3,4,5};
        maxMin(arr);
    }
    
    
}
