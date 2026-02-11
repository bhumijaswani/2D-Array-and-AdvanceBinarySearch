package monuBhaiyaAdvnaceBinarySearch;
import java.util.*;

public class AggressiveCow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int nos=sc.nextInt();
		int noc=sc.nextInt();
		int stalls[]=new int[nos];
		for(int i=0;i<stalls.length;i++) {
			stalls[i]=sc.nextInt();
		}
		System.out.println(largest_possible(stalls,noc));

	}
	public static int largest_possible(int stalls[],int noc) {
		int low=0;
		int high=stalls[stalls.length-1]-stalls[0];
		int ans=0;
		while(low<=high) {
			int mid=(low+high)/2;
			if(isItPossible(stalls,noc,mid)==true) {
				ans=mid;
				low=mid+1;
			}
			else {
				high=mid-1;
			}
		}
		return ans;
	}
	public static boolean isItPossible(int stalls[],int noc,int dist) {
		int pos=stalls[0];
		int cowPlaced=1;
		for(int i=1;i<stalls.length;i++) {
			if(stalls[i]-pos>=dist) {
				cowPlaced=cowPlaced+1;
				pos=stalls[i];
			}
			if(cowPlaced==noc) {
				return true;
			}
		}
		return false;
	}

}
