package array_programs;

import java.util.Scanner;

public class oddorevennumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("enter array limit");
int a=sc.nextInt();
System.out.println("enter the array");
int arr[]=new int[a];
for(int i=0;i<arr.length-1;i++) 
{
	arr[i]=sc.nextInt();
}
System.out.println("the even number is");
	for (int i=0;i<arr.length-1;i++)
	{
		if(arr[i]%2==0)
		{
			System.out.println(arr[i]);
		}
	}
	System.out.println("the odd number is");
	for (int i=0;i<arr.length-1;i++)
		{
			if(arr[i]%2==1)
			{
				System.out.println(arr[i]);
			}
		}
	}
}




