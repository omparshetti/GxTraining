
// 11.	Write a program that prints all prime numbers between 1 and 50 using a while loop

package Sep_09;

public class question11 {

	public static void main(String[] args) {
		
		for(int i=1; i<=50; i++) {
			
			int count=0;			
			if(i==1) {
				continue;
			}
			int j;
		
			for( j=1; j<=i;j++) {
				if(i%j==0) {
					count++;
				}
			}
				
			if(count==2)
			{
				System.out.println(i);
			}
		}
				
	}
}

	


