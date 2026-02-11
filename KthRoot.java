package monuBhaiyaAdvnaceBinarySearch;

public class KthRoot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int k=4;
		int n=16;
		int x= findx(n,k);
		System.out.println(x);

	}
	public static int findx(int n,int k) {
		int ans=0;
		int low=1;
		int high=n;
		while(low<=high) {
			int mid=(low+high)/2;
			if(Math.pow(mid,k)<=n) {
				ans=mid;
				if(Math.pow(mid,k)==n) {
					return ans;
				}else {
					low=mid+1;
				}
			}
			else {
				high=mid-1;
			}
		}
		return ans;
	}

}
