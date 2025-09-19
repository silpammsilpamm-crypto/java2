package java_programs;

public class palindrome_program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int r,sum=0,temp,n=66;
temp=n;
while(n>0)
{
	r=n%10;
	sum=(sum*10)+r;
	n=n/10;
	
}
if (temp==sum)
System.out.println(sum + "the number is palindrome:");
else
	System.out.println(sum + "the number is not palindrome");
}
	}


