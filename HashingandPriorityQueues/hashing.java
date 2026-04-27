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

    public static void main(String[] args){
        int[] nums = {2,7,11,15};
        int target = 9;
        int[] result = twoSum(nums, target);
        System.out.println("the indices of the two numbers are: [" + result[0] + "," + result[1] + "]");

    }
    
}
