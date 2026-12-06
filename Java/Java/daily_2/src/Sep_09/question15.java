package Sep_09;

public class question15 {

	public static void main(String[] args) {
		for(int i=100; i<=200; i++) {
			int j;
			int count=0;
			for(j=1; j<=i; j++) {
							
				if(i==1) {
					continue;
				}
				
			
				for( j=1; j<=i;j++) {
					if(i%j==0) {
						count++;
					}
				}
			}
			if(count==2)
			{
				System.out.println(i);
				break;
			}
		
		}

	}

}
