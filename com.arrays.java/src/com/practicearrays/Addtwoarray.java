package com.practicearrays;

import java.util.Arrays;

public class Addtwoarray {

	public static void main(String[] args) {
		int arr1[]= {1,2,3};
		int arr2[]= {2,4,5};
		int a=arr1.length;
		int b=arr2.length;
		int max=a;
		if(b>max) {
			max=b;
		}
		int arr3[]=new int[max];
		for(int i=0;i<max;i++) {
			arr3[i]=arr1[i]+arr2[i];
		}
		System.out.println(Arrays.toString(arr3));

	}

}
