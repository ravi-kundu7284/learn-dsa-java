package org.com.recursion;


public class TailRecursion {

    static void tailRecursion1(int n) {
        if (n == 1) {
            return;
        }
        System.out.println(n);
        tailRecursion1(n-1);
    }

    static int tailRecursion2(int n,int k) {
        if (n == 0 || n == 1) {
            return k;
        }
       return tailRecursion2(n-1, k*n);
    }
    public static void main(String[] args) {

        tailRecursion1(20);
       int result = tailRecursion2(20,1);
       System.out.println(result);
    }
}
