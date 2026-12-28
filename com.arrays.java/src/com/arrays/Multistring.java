package com.arrays;
import java.util.Arrays;

public class Multistring {

	public static void main(String[] args) {
		String arr[][]=new String[3][2];
		arr[0][0]="Vishnu";
		arr[0][1]="Vamshi";
		arr[1][0]="rahul";
		arr[1][1]="Eshwar";
		arr[2][0]="Banthi";
		arr[2][1]="sushanth";
//		for(int i=0;i<arr.length;i++) {
//			System.out.println(Arrays.toString(arr[i]));
//			for(int j=0;j<arr[i].length;j++) {
//				System.out.println(arr[i][j]);
//			}
//		}
		for(String []a:arr) {
			for(String b:a) {
				System.out.println("The arrays elemenets are: "+b);
			}
		}
	

	}

}
