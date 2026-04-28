package Dsa.array;

import java.util.Arrays;

import java.util.Collections;

public class arrau_1 {

    //find max and min using arras.stream
    public static void findMaxMin(){

        int[] arr = {5, 2, 8, 1, 9};
        int max = Arrays.stream(arr).max().orElse(Integer.MIN_VALUE);
        System.out.println("the maximum element in the array is: " + max);

        int min = Arrays.stream(arr).min().orElse(Integer.MAX_VALUE);
        System.out.println("the minimum element in the array is: " + min);
    }


    //find the sum of all elements in the array using arras.stream
    public static void findSum(){
        int[] arr = {5,2,8,1,9};
        int sum = Arrays.stream(arr).sum();
        System.out.println("the sum of all elements in the array is: " + sum);
    }
    

    //find the average of all elements in the array using arras.stream
    public static void findAverage(){
        int[] arr = {5,2,8,1,9};
        double average = Arrays.stream(arr).average().orElse(0);
        System.out.ptintln("the average of all elements in the array is: " + average);

    }

    //find the count of all elements in the array using arras.stream
    public static void findCount(){
        int[] arr = {5,2,8,1,9};
        long count = Arrays.stream(arr).count();
        System.out.println("the count of all elements in the array is: " + count);
    }

    //find the distinct elements in the array using arras.stream
    //distinct elements are the elements that appear only once in the array
    public static void findDistinct(){
        int[] arr = {5,2,8,1,9,5,2};
        int[] distinct = Arrays.stream(arr).distinct().toArray();
        System.out.println("the distinct elements in the array are;" + Arrays.toString(distinct));
    }


    //find the maximum and minimum element in the array using collections.max and collections.min
    //we need to convert the array to a list first
    //because collections.max and collections.min work with collections and not with arrays
    public static void findMaxMinUsingCollections(){
        int[] arr = {5,2,8,1,9};
        Integer[] arr2 = Arrays.stream(arr).boxed().toArray(Integer[]::new);
        //explain me above line of code
        //Arrays.stream(arr) converts the array to a stream
        //boxed() converts the int stream to an Integer stream
        //toArray(Integer[]::new) converts the stream to an array of Integer
        //we need to convert the int array to an Integer array because collections.max and collections.min work with collections and not with arrays

        int max = Collections.max(Arrays.asList(arr2));
        System.out.println("the maximum element in the array is: " + max);

        int min = Collections.min(Arrays.asList(arr2));
        System.out.println("the minimum element in the array is: " + min);

    }


    //find the maximum and minimum element in the array using for loop
    public static void findMaxMinUsingForLoop(){
        int[] arr = {5,2,8,1,9};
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
        System.out.println("the maximum element in the array is : "  + max);
        System.out.println("the minimum element in the aray is: " + min);
    }

    //find the maximim and min in the array using sorting
    public static void findMaxMinUsingSorting(){
        int[] arr = {5,2,8,1,9};
        Arrays.sort (arr);
        int max = arr[arr.length - 1];
        int min = arr[0];
        System.out.println("the maximum element in the array is: " + max);
        System.out.println("the minimum element in the array is: " + min);
    }

    //Using Enhanced for loop to find max and min in the array
    public static void findMaxMinUsingEnhancedForLoop(){
        int[] arr = {5,2,8,1,9};
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int num : arr){
            if(num > max){
                max = num;
            }
            if(num < min){
                min = num;
            }
        }
        System.out.println("the maximum element in the array is: " + max);
        System.out.println("the minimum element in the array is: " + min);
    }

    //using comparator to find max and min in the array
    //we need to convert the array to a list first because comparator works with collections and not with arrays
   //why comparator works with objects and not with primitive data types?\
   //because comparator works with objects and not with primitive data types because comparator uses the compareTO Method which is defined in the Comparable interface and primitive data types do not implement the Comparable interface
    public static void findMaxMinUsingComparator(){
        int[] arr = {5,2,8,1,9};
        Integer[] arr2 = Arrays.stream(arr).boxed().toArray(Integer[]::new);
        int max = Arrays.stream(arr2).max(Integer::compareTo).orElse(Integer.MIN_VALUE);
        int min = Arrays.stream(arr2).min(Integer::compareTo).orElse(Integer.MAX_VALUE);

        System.out.println("the maximum element in the array is: " + max);
        System.out.println("the minimum element in the array is: " + min);

    }



    public static void main(String[] args){

        findMaxMin();
        findSum();
        findAverage();
        findCount();
        findDistinct();
      

        

    }

    
}
