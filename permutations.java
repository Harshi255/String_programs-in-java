package com.Strings;

public class permutations {
public static void main(String[]args) {
	permutations("abc",0,2);
	
}
static void permutations(String s,int st,int end) {
	if(st==end) {
		System.out.println(s);
		return;
	}
	for(int i=st;i<=end;i++){
		String s1=swap(s,st,i);
		permutations(s1,st+1,end);
		
	}
}
static String swap(String s,int i,int j) {
	char[]a=s.toCharArray();
	char temp=a[i];
	a[i]=a[j];
	a[j]=temp;
	return new String(a);
	
	
}
}
