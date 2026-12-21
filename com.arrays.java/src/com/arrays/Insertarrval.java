package com.arrays;
import java.util.Scanner;
import java.util.Arrays;

public class Insertarrval {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size value: ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter the values: ");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println(Arrays.toString(arr));

	}

}
