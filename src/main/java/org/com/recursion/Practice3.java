package org.com.recursion;


public class Practice3 {

    static int fun1(int n) {
        if (n == 1) {
            return 0;
        }
        return  1 + fun1(n/2);

    }
    public static void main(String[] args) {

        int result = fun1(18);
        System.out.println(result);
    }
}
