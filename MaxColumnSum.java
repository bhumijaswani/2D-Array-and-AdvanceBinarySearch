package twoDimensionalArr_MB;

public class MaxColumnSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[][]= {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
		right(arr);

	}
	public static void right(int arr[][]) {
		int max=Integer.MIN_VALUE;
		int index=0;
		for(int j=0;j<arr[0].length;j++) {
			int curr=0;
			for(int i=0;i<arr.length;i++) {
				curr=curr+arr[i][j];
			}
			if(curr>max) {
				max=curr;
				index=j;
			}
		}
		System.out.println(max);
	}
	public static void colMaxSum(int arr[][]) {
		int currSum=0;
		int maxSum=0;
		int index=0;
		for(int i=0;i<arr.length;i++) {
			currSum=helper(arr[i]);
			if(currSum>maxSum) {
				maxSum=currSum;
				index=i;
			}
		}
		System.out.println(maxSum+" "+index);
	}
	public static int helper(int arr[]) {
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		return sum;
	}
	
}
