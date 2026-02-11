package twoDimensionalArr_MB;

public class MooreVotingAlgo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,1,2,1,2,2,1,2};
		int ans=majority_el(arr);
		System.out.println(ans);

	}
	public static int majority_el(int arr[]) {
		int vote=1;
		int el=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]==el) {
				vote++;
			}
			else {
				vote--;
				if(vote==0) {
					el=arr[i];
					vote=1;
				}
			}
		}
		return el;
	}

}
