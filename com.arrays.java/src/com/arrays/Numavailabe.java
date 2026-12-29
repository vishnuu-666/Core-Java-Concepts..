package com.arrays;
import java.util.Scanner;
import java.util.Arrays;

public class Numavailabe {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the n value: ");
		int size=sc.nextInt();
		System.out.println("Enter the jersey num: ");
		int jno=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter the array values:");
		boolean found=false;
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
			if(arr[i]==jno) {
				found=true;
			}
		}if(found) {
				System.out.println("The num is availabe ");
			}
			else {
				System.out.println("It is not available");
			}
		}

	}


