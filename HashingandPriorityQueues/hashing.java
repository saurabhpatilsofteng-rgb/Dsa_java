package Dsa.HashingandPriorityQueues;

import java.util.HashMap;

public class hashing {

    //two sum problem using hashing
    //example: nums = [2,7,11,15], target = 9
    //output: [0,1] because nums[0] + nums[1] = 2+7 = 9 
    public static int[] twoSum(int[] nums, int target) {
        int[] result = new int[2];
        //hasing
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int complement = target - nums[i];
            if(map.containsKey(complement)){
                result[0] = map.get(complement);
                result[1] = i;
                return result;
            }
            map.put(nums[i],i);
        }
        return result;

    }


    //frequency of elements in an array using hashing
    //example: nums = [1,2,2,3,3,3]
    //output: {1=1, 2=2, 3=3} because 1 appears once, 2 appears twice and 3 appears three times

  public static HashMap<Integer, Integer> frequency(int[] nums){
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i], map.get(nums[i]) + 1);
            }else{
                map.put(nums[i], 1);
            }
        }
        return map;
    }


    public static void main(String[] args){
        int[] nums = {2,7,11,15};
        int target = 9;
        int[] result = twoSum(nums, target);
        System.out.println("the indices of the two numbers are: [" + result[0] + "," + result[1] + "]");

        int[] nums2 = {1,2,2,3,3,3};
        HashMap<Integer, Integer> freq = frequency(nums2);
        System.out.println("the frequency of elements in the array is: " + freq);
    }

    
    
}
