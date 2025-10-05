package com.Strings;

public class replace {
	public static void main(String[]args) {
		String s="pool";
		String res="";
		for(int i=0;i<s.length();i++) {
			char c=s.charAt(i);
			if(c=='o') {
				res+='x';
			}else {
				res+=c;
				
				
			}
		}
			System.out.println(res);
		}
	}


