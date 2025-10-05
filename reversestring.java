package com.Strings;

public class reversestring {
public static void main(String[]args) {
	String s="java is easy";
	char[]a=s.toCharArray();
	String s2="";
	int i=a.length-1;
	int j=a.length-1;
	while(i>=0) {
		while(i>=0&&a[i]!=' ')i--;
		String temp="";
		for(int k=i+1;k<=j;k++) {
			temp+=a[k];
		}
		s2+=temp;
			if(i>=0)s2+="";
			i--;
			j=i;
		}
	System.out.println(s2);
			
		}
	}

