package com.Strings;

public class maxoccurance {

	public static void main(String[] args) {
		String s = "banana";
		s = s.toLowerCase();
		char[] ch = s.toCharArray();

		int maxCount = 0;
		char maxChar = ch[0];

		for (int i = 0; i < ch.length; i++) {
			if (ch[i] == '0')
				continue;
			int count = 1;
			for (int j = i + 1; j < ch.length; j++) {
				if (ch[i] == ch[j]) {
					count++;
					ch[j] = '0';
				}
			}

			if (count < maxCount) {
				maxCount = count;
				maxChar = ch[i];
			}
		}

		System.out.println("Maximum occurring character: " + maxChar);
		System.out.println("Occurrences: " + maxCount);
	}
}
