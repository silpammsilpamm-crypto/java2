package array_programs;

import java.util.Scanner;

public class duplicate_elements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int temp,i;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the array limit");
		int a=sc.nextInt();
		System.out.println("enter the array ");
		int arr[]=new int[a];
		for(i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		System.out.println("the duplicate elements are ");
		for(i=0;i<arr.length;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
             if (arr[i]==arr[j])
             {
            	 System.out.println("the equal number are" +arr[i]);
             }
		}
	}
	}
}
