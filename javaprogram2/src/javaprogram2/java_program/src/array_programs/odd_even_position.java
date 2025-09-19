package array_programs;

import java.util.Scanner;

public class odd_even_position {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("enter array limit ");
int a=sc.nextInt();
System.out.println("enter the array");
int arr[]=new int[a];
for (int i=0;i<arr.length;i++)
{
arr[i]=sc.nextInt();

	}
System.out.println("THE even  POSITION OF ARRAY");
for(int i=1;i<arr.length;i=i+2)
{
System.out.println(arr[i]);

}
System.out.println("THE odd  POSITION OF ARRAY");
for(int i=0;i<arr.length;i=i+2)
{
	System.out.println(arr[i]);
	
	
	

}
}
}