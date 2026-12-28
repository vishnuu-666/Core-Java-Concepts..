package com.arrays;
import java.util.Arrays;

public class Multidimensionarrys {

	public static void main(String[] args) {
		int [][]arr=new int[3][2];
		arr[0][0]=21;
		arr[0][1]=22;
		arr[1][0]=23;
		arr[1][1]=24;
		arr[2][0]=25;
		arr[2][1]=26;
		//		for(int i=0;i<arr.length;i++) {
		//			System.out.println(Arrays.toString(arr[i]));
		//			for(int j=0;j<arr[i].length;j++) {
		//				System.out.print(arr[i][j]+" ");
		//				
		//			}
		for(int[]a:arr) {
			for(int b:a) {
				System.out.println("Arrays elements are: "+b);
				System.out.println();			
			}

		}
	}
}


		

	


