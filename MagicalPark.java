package twoDimensionalArr_MB;

import java.util.Scanner;

public class MagicalPark {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*Scanner sc=new Scanner(System.in);
		int row=sc.nextInt();
		int column=sc.nextInt();
		String arr[][]=new String[row][column];
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[0].length;j++) {
				arr[i][j]=sc.next();
			}
		}*/
		char arr[][]= {{'.','.','*','.'},{'.','#','.','.'},{'*','*','.','.'},{'.','#','*','*'}};
		int strength=20;
		int k=5;
		magic(arr,k,strength);


	}
	public static void magic(char arr[][],int k,int str) {
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[0].length;j++) {
				if(str<k) {
					System.out.println("No");
					return;
				}
				if(arr[i][j]=='.') {
					str=str-2;
				}
				else if(arr[i][j]=='*') {
					str=str+5;
				}
				else {
					break;
				}
				if(j!=arr[0].length-1) {
					str=str-1;
				}
			}
		}
		if(str>=k) {
			System.out.println("Yes");
			System.out.println(str);
		}
		else {
			System.out.println("No");
		}
		}
	}


