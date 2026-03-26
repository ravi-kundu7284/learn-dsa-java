package org.com.recursion;

// check if the given string is palindrome or not
public class CheckPalindrome {

    static boolean checkPalindrome(String str, int start, int end) {
        if (start >= end) {
            return true;
        }
        return str.charAt(start) == str.charAt(end) &&  checkPalindrome(str, start+1, end-1);
    }
    public static void main(String[] args) {

     boolean result =  checkPalindrome( "madam", 0, "madam".length()-1);
     System.out.println(result);
    }
}
