package twoDimensionalArr_MB;

public class SearchinTwoDim {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[][]= {{1,4,7,11,15},{2,5,8,12,19},{3,6,9,22},{10,13,14,17,24},{18,21,23,26,30}};
		int target=14;
		int ans= search(arr,target);
		System.out.println(ans);

	}
	public static int search(int arr[][],int target) {
		int i=0;
		int j=arr[0].length-1;
		while(i<arr.length && j>=0) {
			if(arr[i][j]==target) {
				return 1;
			}
			else if(arr[i][j]<target) {
				i=i+1;
			}
			else {
				j=j-1;
			}
		}
		return 0;
	}

}
