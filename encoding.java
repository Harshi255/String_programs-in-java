package com.Strings;

public class encoding {
    public static void main(String[] args) {
        System.out.println(isencode("Java", 1));

    }

    static String isencode(String s, int n) {
        char[] ch = s.toCharArray();

        for (int i = 0; i < ch.length; i++) {
            if (Character.isUpperCase(ch[i])) {
                ch[i] = (char) (((ch[i] + n - 'A' + 26) % 26) + 'A');
            } else if (Character.isLowerCase(ch[i])) {
                ch[i] = (char) (((ch[i] + n - 'a' + 26) % 26) + 'a');
            }
        }

        return new String(ch);
    }

    static String isdecode(String s, int n) {
        return isencode(s, -n);
    }
}
