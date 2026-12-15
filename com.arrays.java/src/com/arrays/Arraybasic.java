package com.arrays;

public class Arraybasic {

	public static void main(String[] args) {
//		int[]arr=new int[5];
		int[]arr= {21,22,23,24,25};
//		arr[0]=11;
//		arr[1]=12;
//		arr[2]=13;
//		arr[3]=14;
//		arr[4]=15;
//		for(int i=0;i<arr.length;i++) {
//			if(arr[i]%2==0) {
//			System.out.println(arr[i]);
			for(int a:arr) {
				if(a%2==0) {
				System.out.println(a);
			}
		}

	}
}


