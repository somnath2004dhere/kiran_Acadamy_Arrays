package com.tka.jan14;

public class Example {

	public static void main(String[] args) {
		
		int size=5;
		int arr[]=new int[size];
		
		arr[0]=10;
		arr[1]=20;
		arr[2]=30;
		arr[3]=40;
//		arr[4]="nick";  //compile -time error  Type mismatch: cannot convert from String to int
		arr[4]=50;
		
		System.out.println(arr);
		
		int marks[]= {56,67,78,89,99};
		for (int i = 0; i < marks.length; i++) {
			
			if(marks[i]>90)
			System.out.println(i+"----->"+marks[i]);
		}
		
		for(int m:marks) {
			if(m>90)
				System.out.println(m);
		}
	}
}
