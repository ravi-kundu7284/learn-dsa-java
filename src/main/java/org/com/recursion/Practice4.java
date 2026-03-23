package org.com.recursion;


public class Practice4 {

    static void fun1(int n) {
        if (n == 1) {
            return;
        }
        fun1(n/2);
        System.out.println(n%2);

    }
    public static void main(String[] args) {

        fun1(7);
    }
}
