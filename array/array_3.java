import java.util.HashMap;
import java.util.Map;

public class array_3 {


    
//sub array sum = k
public static int subArraySum(int[] arr,int k){\
    Map<Integer, Integer> map = new HashMap<>(); // hasha map is a data structure that stores key value pairs

    map.put(0,1);  // map.put(key,value) as bese the key is 0 and value is 1

    int sum = 0;  // sum of subarray intially we have 0
    int count = 0; // count of subarray intially we have 0


    for(int num : arr){  // this loop called for each element in the array that take arry in num
        sum += num; // this is sum = sum + num


        if(map.containsKey(sum - k)){  // if map contains sum - k means if sum - k is present in the map
            count += map.get(sum - k); // count = count + map.get(sum -k) means count = count + value of sum - k
        }

        map.put(sum,map.getOrDefault(sum,0) + 1); // map.put(sum,map.getOrDefault(sum,0) meass map.put(sum,value of sum) here + 1 means value of sum + 1
    }

    return count;

    //if arr = [1,1,1] and k = 2 then output = 2
    //1 step 1 + 1 = 2
    //2 step 2 + 1 = 3
    //3 step 3 + 1 = 4

    //in code sum = 1 + 1 = 2
    //sum = 2 + 1 = 3
    //sum = 3 + 1 = 4

    //sum - k = 2 - 2 = 0
    // sum - k = 3 - 2 = 1
    // sum - k = 4 - 2 = 2

  

}


//product of subarray Except Self

public static int[] productExceptSelf(int[] arr) {
    int n = arr.length;
    int[] result = new int[n];

    // Step 1: Left product
    result[0] = 1;
    for (int i = 1; i < n; i++) {
        result[i] = result[i - 1] * arr[i - 1];
    }

    // Step 2: Right product
    int right = 1;
    for (int i = n - 1; i >= 0; i--) {
        result[i] = result[i] * right;
        right *= arr[i];
    }

    return result;
}


   public static void main(String[] args){

   }
    
}
