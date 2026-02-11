package twoDimensionalArr_MB;
import java.util.*;

public class PainterPartition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int k=sc.nextInt();
		int n=sc.nextInt();
		int boards[]=new int[n];
		for(int i=0;i<n;i++) {
			boards[i]=sc.nextInt();
		}
		System.out.println(minimum_time(boards,k));

	}
	public static int minimum_time(int boards[],int nop) {
		int low=0;
		int high=0;
		int ans=0;
		for(int i=0;i<boards.length;i++) {
			high=high+boards[i];
		}
		while(low<=high) {
			int mid=(low+high)/2;
			if(IsItPossible(boards,nop,mid)==true) {
				ans=mid;
				high=mid-1;
			}
			else {
				low=mid+1;
			}
		}
		return ans;
	}
	public static boolean IsItPossible(int boards[],int nop,int mid) {
		int painter=1;
		int timePainted=0;
		int i=0;
		while(i<boards.length) {
			if(timePainted+boards[i]<=mid) {
				timePainted=timePainted+boards[i];
				i++;
			}
			else {
				painter++;
				timePainted=0;
			}
			if(painter>nop) {
				return false;
			}
		}
		return true;
	}

}
