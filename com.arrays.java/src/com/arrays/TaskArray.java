package com.arrays;

public class TaskArray {

	public static void main(String[] args) {
		int arr[]= {16,17,4,3,5,2};
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				if(arr[i]<arr[j]) {
	        System.out.println(arr[j]);
				
			}

		}

	}
	}
}
