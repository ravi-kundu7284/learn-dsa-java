package org.com.recursion;

// sum of first n natural numbers  - n * (n+1) / 2
public class Practice5 {

    static int getSum(int n) {
        if (n < 0) {
            return n;
        }
        return n + getSum(n-1);
    }
    public static void main(String[] args) {

     int result =  getSum(7);
     System.out.println(result);
    }
}
