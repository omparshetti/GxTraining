package October_24;

import java.io.IOException;

public class Main {

	public static void main(String[] args) throws InterruptedException, IOException{
		
		HTTPClient1 httpClient1 = new HTTPClient1();
		HTTPClient2 httpClient2 = new HTTPClient2();
		
		httpClient1.display();
		httpClient2.httpClientDemo();

	}

}
