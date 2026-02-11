package twoDimensionalArr_MB;

public class AntiSpiralPrint {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[][]= {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
		antispiral(arr);
	}
	public static void antispiral(int arr[][]) {
		int minr=0;
		int minc=0;
		int maxr=arr.length-1;
		int maxc=arr[0].length-1;
		int te=arr.length*arr[0].length;
		int c=0;
		while(c<te) {
			// 1. min row to max row and mic fixed
			for(int i=minr;i<=maxr && c<te;i++) {
				System.out.print(arr[i][minc]+", ");
				c=c+1;
			}
			minc++;
			//2. mincol to maxcolm and maxrow fixed
			for(int j=minc;j<=maxc && c<te;j++) {
				System.out.print(arr[maxr][j]+", ");
				c=c+1;

			}
			maxr--;
			//3. max row to minrow and maxcol fixed
			for(int k=maxr;k>=minr && c<te;k--) {
				System.out.print(arr[k][maxc]+", ");
				c=c+1;

			}
			maxc--;
			// maxc to minc and min row fixed
			for(int i=maxc;i>=minc && c<te;i--) {
				System.out.print(arr[minr][i]+", ");
				c=c+1;

			}
			minr++;
		}
		System.out.println("END");
		
	}

}
