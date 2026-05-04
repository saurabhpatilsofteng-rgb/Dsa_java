import java.util.Stack;

public class array_4 {


    //Max Subarray Sum
    //example: nums = [-2,1,-3,4,-1,2,1,-5,4]
    //output: 6 because subarray [4,-1,2,1] has the largest sum
    public static int maxSubArray(int[] arr) {
    int curr = arr[0];
    int maxSoFar = arr[0];

    for (int i = 1; i < arr.length; i++) {
        curr = Math.max(arr[i], curr + arr[i]);
        maxSoFar = Math.max(maxSoFar, curr);
    }
    return maxSoFar;
}


//Max Product Subarray
//example: nums = [2,3,-2,4]
//output: 6 because subarray [2,3] has the largest product
public static int maxProduct(int[] nums) {
    int maxProd = nums[0];
    int minProd = nums[0];
    int result = nums[0];

    for (int i = 1; i < nums.length; i++) {
        int curr = nums[i];
        int tempMax = maxProd;

        maxProd = Math.max(curr, Math.max(curr * maxProd, curr * minProd));
        minProd = Math.min(curr, Math.min(curr * tempMax, curr * minProd));

        result = Math.max(result, maxProd);
    }
    return result;
}


//Trapping Rain Water
//example: height = [0,1,0,2,1,0,1,3,2,1,2,1]
//output: 6 because the area is 6

public static int trap(int[] height) {
    int left = 0, right = height.length - 1;
    int leftMax = 0, rightMax = 0;
    int water = 0;

    while (left < right) {
        if (height[left] < height[right]) {
            if (height[left] >= leftMax) {
                leftMax = height[left];
            } else {
                water += leftMax - height[left];
            }
            left++;
        } else {
            if (height[right] >= rightMax) {
                rightMax = height[right];
            } else {
                water += rightMax - height[right];
            }
            right--;
        }
    }
    return water;
}


//Largest Rectangle in Histogram
//example: heights = [2,1,5,6,2,3]
//output: 10 because the largest rectangle is 5*3 = 15

public static int largestRectangleArea(int[] heights) {
    Stack<Integer> stack = new Stack<>();
    int maxArea = 0;
    int n = heights.length;

    for (int i = 0; i <= n; i++) {
        int h = (i == n) ? 0 : heights[i];

        while (!stack.isEmpty() && h < heights[stack.peek()]) {
            int height = heights[stack.pop()];
            int width = stack.isEmpty() ? i : i - stack.peek() - 1;
            maxArea = Math.max(maxArea, height * width);
        }

        stack.push(i);
    }

    return maxArea;
}

    public static void main(String[] args){

    }
    
}
