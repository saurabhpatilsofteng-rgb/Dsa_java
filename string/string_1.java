package Dsa.string;

public class string_1 {

    //Reverse String
    public static String reverse(String s) {
    char[] arr = s.toCharArray();
    int left = 0, right = arr.length - 1;

    while (left < right) {
        char temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++; right--;
    }
    return new String(arr);
}


//Reverse Words in String
public static String reverseWords(String s) {
    String[] words = s.trim().split("\\s+");
    StringBuilder sb = new StringBuilder();

    for (int i = words.length - 1; i >= 0; i--) {
        sb.append(words[i]).append(" ");
    }
    return sb.toString().trim();
}

//Swap Even–Odd Characters
public static String swapEvenOdd(String s) {
    char[] arr = s.toCharArray();

    for (int i = 0; i < arr.length - 1; i += 2) {
        char temp = arr[i];
        arr[i] = arr[i + 1];
        arr[i + 1] = temp;
    }

    return new String(arr);
}




  

    //reverse a string using StringBuilder 
    public static String reverseString(String str){
        
    }

   
    
}
