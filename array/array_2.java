package Dsa.array;

import java.util.*;

public class array_2 {

    // Intersection of two sorted arrays
    public static List<Integer> insertion(int[] arr1, int[] arr2) {

        int i = 0, j = 0;
        List<Integer> list = new ArrayList<>();

        Arrays.sort(arr1); // ensure sorted
        Arrays.sort(arr2);

        while (i < arr1.length && j < arr2.length) {

            if (arr1[i] == arr2[j]) {
                list.add(arr1[i]);
                i++;
                j++;
            } 
            else if (arr1[i] < arr2[j]) {
                i++;
            } 
            else {
                j++;
            }
        }
        return list;
    }



    //merge two sorted arrays
    public static int[] merge(int[] arr1, int [] arr2){
        int i = 0, j = 0, k = 0;
        int [] result = new int[arr1.length + arr2.length];
        while(i < arr1.length && j < arr2.length){

            if(arr1[i] <= arr2[j]){
                result[k++] = arr1[i++];
            }else{
                result[k++] = arr[j++];
            }
            
        }

        while (i< a.length) {
            result[k++] = arr1[i++];
            
        }


        while(j < b.length){
            result[k++] = arr2[j++];
        }

    }


// explain me above code in details
//merge two sorted arrays
//example : arr1 = [1,3,4,5] arr2 = [2,4,6,8] output = [1,2,3,4,4,5,6,8]
//if a[i] <= b[j] then result[k++] = a[i++] means result[k] = a[i] and k++ and i++ means k = k+1 and i = i+1
//means 


//two sum in array 
public static int[] twoSum(int[] nums, int target){

    Map<Integer, Integer> map = new HashMap<>();

    for(int i = 0; i < arr.length; i++){
        int diff = target - arr[i];


        if(map.containsKey(diff)){
            return new int[]{map.get(diff), i};
        }
        else{
            map.put(arr[i],i);
        }

        return new int[]{-1,-1};
    }


    //maximum Sum subarray of size k
    public static int maxSumK(int[] arr, int k) {
    int windowSum = 0;

    // First window
    for (int i = 0; i < k; i++) {
        windowSum += arr[i];
    }

    int maxSum = windowSum;

    // Slide window
    for (int i = k; i < arr.length; i++) {
        windowSum += arr[i] - arr[i - k];
        maxSum = Math.max(maxSum, windowSum);
    }

    return maxSum;
}


//sub array sum = k
public static int subArraySum(int[] arr,int k){\
    Map<Integer, Integer> map = new HashMap<>(); // hasha map is a data structure that stores key value pairs

    map.put(0,1);

    int sum = 0;
    int count = 0;


    for(int num : arr){
        sum += num;

        if(map.containsKey(sum - k)){
            count += map.get(sum - k);
        }

        map.put(sum,map.getOrDefault(sum,0) + 1);
    }

    return count;


}
   










    public static void main(String[] args) {

        int[] arr1 = {1, 3, 2, 4};
        int[] arr2 = {2, 4, 6, 8};

        List<Integer> result = insertion(arr1, arr2);

        System.out.println(result);
    }
}