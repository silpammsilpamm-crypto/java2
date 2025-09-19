package array_programs;

import java.util.Scanner;

public class sorting_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int temp,i;
Scanner sc=new Scanner(System.in);
System.out.println("enter the array limit");
int a=sc.nextInt();
System.out.println("enter the array ");
int arr[]=new int[a];
for( i=0;i<arr.length;i++)
{
	arr[i]=sc.nextInt();
}
for(i=0;i<arr.length;i++)
{
	for (int j=i+1;j<arr.length;j++)
	{
		if(arr[i]>arr[j])
		{
			temp=arr[i];
			arr[i]=arr[j];
			arr[j]=temp;
			
		}
	}
}
System.out.println("the ascending of array is ");
for( i=0;i<arr.length;i++)
{
	System.out.println(arr[i]);
	
}
System.out.println("the smallest elements is" +arr[0]);

System.out.println("the largest number is" +arr[arr.length-1]);
	}

}
