package twoDimensionalArr_MB;
import java.util.Scanner;

public class BookAllocation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int books[]= {10,20,30,40};
		int nos=2;
		int sol=minimum_page(books,nos);
		System.out.println(sol);
		

	}
	public static int minimum_page(int books[],int nos) {
		int low=0;
		int high=0;
		int ans=0;
		for(int i=0;i<books.length;i++) {
			high=high+books[i];
		}
		while(low<=high) {
			int mid=(low+high)/2;
			if(IsItPossible(books,nos,mid)==true) {
				ans=mid;
				high=mid-1;
			}
			else {
				low=mid+1;
			}
		}
		return ans;
		
	}
	public static boolean IsItPossible(int pages[],int nos,int maxpages) {
		int i=0;
		int pagesread=0;
		int student=1;
		while(i<pages.length) {
			if(pagesread+pages[i]<=maxpages) {
				pagesread=pagesread+pages[i];
				i++;
			}
			else {
				student=student+1;
				pagesread=0;
			}
			if(student>nos) {
				return false;
			}
		}
		return true;
	}
	

}
