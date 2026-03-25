import java.util.Scanner;

class Main{
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		
		String ans=num%2==0 ? "Even" : "odd";
		System.out.println(ans);
		
		sc.close();
	}
}