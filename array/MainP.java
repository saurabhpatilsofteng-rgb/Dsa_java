
import java.util.Arrays;

public class MainP {

    static void findLargestSmallest(int[] arr){

        int largest  = arr[0];
        int smallest = arr[0];


        for(int num: arr){

            if(num > largest){
                largest = num;
            }

            if(num < smallest){
                smallest = num;
            }
        }

        System.err.println("Largest" + largest);
        System.err.println("smallest" + smallest);
    }

   static void findSecondLargest(int[] arr) {

    int largest = Integer.MIN_VALUE;
    int secondLargest = Integer.MIN_VALUE;

    for (int num : arr) {

        if (num > largest) {
            secondLargest = largest;
            largest = num;
        }
        else if (num > secondLargest && num != largest) {
            secondLargest = num;
        }
    }

    System.out.println("Second Largest: " + secondLargest);
}
static void reverseArray(int[] arr) {

    int left = 0;
    int right = arr.length - 1;

    while (left < right) {

        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        left++;
        right--;
    }

    System.out.println(Arrays.toString(arr));
}


static void removeDuplicates(int[] arr){
    int j = 0;

     for (int i = 1; i < arr.length; i++) {

        if (arr[i] != arr[j]) {
            j++;
            arr[j] = arr[i];
        }
    }



    for(int i = 0; i <= j; i++){
        System.out.println(" remove duplicate arr is " + arr[i]);
    }
}

static void findMissingNumber(int[] arr, int n){

    int expectedSum = n * (n + 1) / 2;

    int actualSum = 0;

    for(int num : arr){
        actualSum += num;
    }

    int missing = expectedSum - actualSum;

    System.out.println("the missing Number is " + missing);

}

    public static void main(String[] args) {
        
        int[] arr = {1,2,3,4,5};

        findLargestSmallest(arr);
    }
    
}
