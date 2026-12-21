package com.arrays;

public class Mostcount {

	public static void main(String[] args) {
		int[]arr= {2,3,5,7,3,8,3};
		int maxcount=0;
		int maxElement=0;
		for(int i=0;i<arr.length;i++) {
			int count=0;
			for(int j=0;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					count++;
				}
			}
			if(count>maxcount) {
				maxcount=count;
				maxElement=arr[i];
			}
		
		}
		System.out.println("The max count is:"+maxcount);
		System.out.println("The max element is :"+maxElement);
		

	}

}
