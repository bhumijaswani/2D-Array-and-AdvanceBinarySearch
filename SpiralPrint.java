package twoDimensionalArr_MB;

public class SpiralPrint {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[][]= {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
		spiral(arr);
	}
	public static void spiral(int arr[][]) {
		int minr=0;
		int minc=0;
		int maxr=arr.length-1;
		int maxc=arr[0].length-1;
		int te=arr.length*arr[0].length;
		int count=0;
		while(count<te) {
			// row-0 fixed col 0 to maxc
			for(int i=minc;i<=maxc && count<te;i++) {
				System.out.print(arr[minr][i]+" ");
				count=count+1;
			}
			minr=minr+1;
			// row - 1 to maxr and col fixed maxc
			for(int j=minr;j<=maxr&& count<te;j++) {
				System.out.print(arr[j][maxc]+" ");
				count=count+1;

			}
			maxc=maxc-1;
			//maxc to min c and row is fixed maxr
			for(int k=maxc;k>=minc && count<te;k--) {
				System.out.print(arr[maxr][k]+" ");
				count=count+1;

			}
			maxr=maxr-1;
			//maxr to minr and minc fixed
			for(int i=maxr;i>=minr && count<te;i--) {
				System.out.print(arr[i][minc]+" ");
				count=count+1;

			}
			minc=minc+1;	
		}
		
		
	}

}
