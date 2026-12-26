package com.arrays;
import java.util.Arrays;

public class Twoarrayinone {

	public static void main(String[] args) {
		int arr1[]= {1,2,3};
		int arr2[]= {2,4,5};
		int arr3[]=new int[arr1.length+arr2.length];
		for(int i=0;i<arr1.length;i++) {
			arr3[i]=arr1[i];
		}
		for(int j=0;j<arr2.length;j++) {
			arr3[arr1.length+j]=arr2[j];
		}
		System.out.println("The combined value are:"+Arrays.toString(arr3));
	}

	}


