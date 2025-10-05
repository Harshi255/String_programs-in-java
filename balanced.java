package com.Strings;

public class balanced {

	public static void main(String[] args) {

		System.out.println(isbalanced("{[()]}"));
	}

	static boolean isbalanced(String s) {
		s = removechars(s);
		while (s.contains("[]") || s.contains("()") || s.contains("{}")) {
			s = s.replace("[]", "");
			s = s.replace("()", "");
			s = s.replace("{}", "");

		}
		return s.length() == 0;
	}

	static String removechars(String s) {
		String s1 = "";
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (c == '[' || c == '(' || c == '{' || c == ']' || c == ')' || c == '}') {
				s1 += c;
			}

		}
		return s1;
	}
}
