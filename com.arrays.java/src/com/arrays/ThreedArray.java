package com.arrays;
import java.util.Arrays;

public class ThreedArray {

	public static void main(String[] args) {
//		int arr[][][]=new int[3][3][3];  //Tree - 1) is 1st array..2)-is how much row in a array..3)-how many coulums in array..
		int arr[][][]={{{1,2,3},{4,5,6},{7,8,9}},{{10,11,12},{0,0,0},{13,14,15}},{{16,17,18},{0,0,0},{19,20,21}}};
//		arr[0][0][0]=21;
//		arr[0][0][1]=22;
//		arr[0][0][2]=23;
//		arr[0][1][0]=24;
//		arr[0][1][1]=25;
//		arr[0][1][2]=26;
//		arr[0][2][0]=27;
//		arr[0][2][1]=28;
//		arr[0][2][2]=29;
//		arr[1][1][1]=100;
//		arr[1][2][2]=200;
//		arr[2][1][2]=300;
//		arr[2][2][2]=400;
		for(int a[][]:arr) {
			for(int[]b:a) {
				for(int c:b) {
					System.out.print(c+" ");
				}
				System.out.println();

			}
			System.out.println();
		}

	}

}
