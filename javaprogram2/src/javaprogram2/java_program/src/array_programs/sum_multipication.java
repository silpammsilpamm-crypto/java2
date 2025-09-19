package array_programs;

import java.util.Scanner;

public class sum_multipication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum=0,mult=1;
Scanner sc=new Scanner(System.in);
System.out.println("enter the array limit");
int a=sc.nextInt();
System.out.println("enter array");
int arr[]=new int[a];
for(int i=0;i<arr.length;i++)
{
	arr[i]=sc.nextInt();		
}
System.out.println("sum of arrays");
for(int i=0;i<arr.length;i++)
{
	sum=sum+arr[i];
}
System.out.println(sum);
System.out.println("the multiplication is  ");
for (int i=0;i<arr.length;i++)
{
	mult=mult*arr[i];
}
System.out.println(mult);
	
	}

}
