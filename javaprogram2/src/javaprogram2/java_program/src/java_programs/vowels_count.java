package java_programs;

import java.util.Scanner;

public class vowels_count {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("enter string");
String s=sc.nextLine();
int c=0,c1=0;
{
	for(int i=0;i<s.length();i++)
	{
		if(s.charAt(i)=='A' || s.charAt(i)=='E' || s.charAt(i)=='I'|| s.charAt(i)=='O' || s.charAt(i)=='U')
			
	
	{
		 c++;
		
	}
	else
	{
		c1++;
		
	}
	System.out.println(c);
}


}
	}
}


