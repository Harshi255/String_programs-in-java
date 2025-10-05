package com.Strings;

public class panagram {
	public static void main(String[]args) {
		System.out.println(ispanagram("A quick brown fox jumps over the lazy dog"));
	}
static boolean ispanagram(String s) {
	String s1=s.toLowerCase();
	for(char c='a';c<='z';c++) {
		if(s.indexOf(c)==-1)return false;
	}
	return true;
	
}
}
