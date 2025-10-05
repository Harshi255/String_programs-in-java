package com.Strings;

public class consecutivesum1 {
    public static void main(String[] args) {
        String s = "aabbccddee";
        String s1 = "";
        char[] a = s.toCharArray();
        int i = 0;

        while (i < a.length) {
            char c = a[i];
            int count = 1; 
            i++;

            
            while (i < a.length && a[i] == c) {
                count++;
                i++;
            }

            s1 += count + "" + c; 
        }

        System.out.println(s1);
    }
}
