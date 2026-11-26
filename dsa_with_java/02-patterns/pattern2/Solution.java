import java.util.Scanner;
class Solution{
	public static void main(String args[]){
		System.out.print("Enter an integer: ");
		Scanner input = new Scanner(System.in);
		int n = input.nextInt();
		int f = 1;
		for(int i = 1; i <= n; i++){
			for(int j = 1; j <= i; j++){
				System.out.print(f);
				f++;
			}
			System.out.println();
		}
	}
}