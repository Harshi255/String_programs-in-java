package com.Strings;

public class consecutivesum {
    public static void main(String[] args) {
        String s = "dev12lo45e";
        char[] a = s.toCharArray();
        int i = 0;
        int sum = 0;

        while (i < a.length) {
            int n = 0;
  while (i < a.length && a[i] >= '0' && a[i] <= '9') {
                n = (n * 10) + (a[i] - '0');
                i++;
            }

            sum += n; 
            i++;
        }

        System.out.println(sum);
    }
}
