package com.Strings;

public class reversewords {
public static void main(String[]args) {
	String s="java is easy";
	char[]a=s.toCharArray();
	String s1="";
	int i=0;
	int j=0;
	while(i<a.length) {
		while(j<a.length&&a[j]!=' ')j++;
		String temp="";
		for(int k=j-1;k>=i;k--) {
			temp+=a[k];
		}
			s1+=temp;
			if(j<a.length)s1+="";
			j++;
			i=j;
			
		}
		System.out.println(s1);
	}
}

