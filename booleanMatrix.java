package twoDimensionalArr_MB;

import java.util.Scanner;

public class booleanMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int row=sc.nextInt();
		int column=sc.nextInt();
		int arr[][]=new int[row][column];
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[0].length;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		change(arr);

	}
	public static void change(int arr[][]) {
		int arr1[][]= new int [arr.length][arr[0].length];
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[0].length;j++) {
					arr1[i][j]=arr[i][j];
				}
		}
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[0].length;j++) {
				if(arr[i][j]==1) {
					for(int k=0;k<arr.length;k++) {
						arr1[k][j]=1;
					}
					for(int m=0;m<arr[0].length;m++) {
						arr1[i][m]=1;
					}
				}
			}
		}
		display(arr1);
	}
	public static void display(int arr[][]) {
		for(int l=0;l<arr.length;l++) {
			for(int n=0;n<arr[l].length;n++) {
				System.out.print(arr[l][n]+" ");
			}
			System.out.println();
		}

	}

}
