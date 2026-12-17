package com.arrays;
import java.util.Arrays;


public class Arrayreversed {

	public static void main(String[] args) {
//		int arr[]= {2,5,6,11,8,7};
//		int temp=0;
//		//		for(int i=arr.length-1;i>=0;i--) {
//		//			System.out.print(arr[i]);
//		int rev[]=new int[arr.length];
//		for(int i=0;i<arr.length;i++) {
//			rev[i]=arr[arr.length-1-i];}
//		System.out.println("afterararyis:"+Arrays.toString(rev));}}

	
           int arr[]= {2,5,6,8,7};
           int temp=0;
           int start=0;
           int end=arr.length-1;
           while(start<end) {
        	   temp=arr[start];
        	   arr[start]=arr[end];
        	   arr[end]=temp;
        	   start++;
        	   end--;
           }
           System.out.println("Afterarrayis:"+Arrays.toString(arr));
           
	}
}
