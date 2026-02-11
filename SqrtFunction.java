package twoDimensionalArr_MB;
import java.util.*;

public class SqrtFunction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		long square=sc.nextLong();
		System.out.println(sqrt(square));
	}
	public static long sqrt(long x) {
		if(x==0) {
			return 0;
		}
		long low=1;
		long high=x;
		long ans=0;
		while(low<=high) {
			long mid=low+((high-low)/2);
			if(mid<=x/mid ) {
				ans=mid;
				if((mid+1)>x/(mid+1)) {
					return ans;
				}
				low=mid+1;
			}
			else {
				high=mid-1;
			}
		}
		return ans;
	}

}
