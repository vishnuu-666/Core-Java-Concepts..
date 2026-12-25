package com.arrays;

public class Threedstring {

	public static void main(String[] args) {
		String arr[][][]={{{"a","b","c"},{"d","e","f"},{"g","h","i"}},{{"j","k","l"},{"m","n","o"},{"p","q","r"}},{{"s","t","u"},{"v","w","x"},{"y","z","7"}}};
		for(String [][]a:arr) {
			for(String[]b:a) {
				for(String c:b) {
					System.out.print(c+" ");
				}
				System.out.println();
			}
			System.out.println();
		}
	}

}
