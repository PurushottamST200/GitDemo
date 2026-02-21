//Java program to calculate the sum of digits of a number
import java.util.Scanner;
public class Mains
{
	public static void main(String[] args) {
		int temp,sum=0;
		System.out.print("Enter the number : ");
		Scanner sc = new Scanner(System.in);		
		int n=sc.nextInt();
		while(n>0){
			temp=n%10;
			sum=sum+temp;
			n=n/10;
		}
		System.out.println("sum of number is :"+sum);
	}
}