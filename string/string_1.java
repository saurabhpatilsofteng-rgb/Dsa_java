package Dsa.string;

public class string_1 {

    //reverse a string
    public static void main(String[] args){
        String str = "hello world";
        String rev = "";
        for(int i = str.length() - 1; i >= 0; i--){
            rev += str.charAt(i);
        }
        System.out.println("the reversed string is:" + rev);

        reverseString("hello world");
    }

    //but you said string in java is immutable, so how can we reverse a string using concatenation?
    //the above code is not efficient because it creates a new string every time we concatenate, so we can use StringBuilder to reverse a string


    //reverse a string using StringBuilder 
    public static String reverseString(String str){
        StringBuilder sb = new StringBuilder(str); // stringBuilder is a mutable sequence of characters
        return sb.reverse().toString(); //tosting converts stringBuilder to string
    }

   
    
}
