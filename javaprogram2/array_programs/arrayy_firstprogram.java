package array_programs;

import java.util.Scanner;

public class arrayy_firstprogram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("enter first array limit");
int a =sc.nextInt();
System.out.println("enter first array");
int arr1[]=new int[a];
for(int i=0;i<arr1.length-1;i++)
{
	arr1[i]=sc.nextInt();
		
}
int arr2[]=new int[arr1.length];

for(int i=0;i<arr1.length-1;i++)
{
	arr2[i]=arr1[i];
}
for(int i=0;i<arr2.length-1;i++)
{
	System.out.println(arr2[i]);
}

	}

}
