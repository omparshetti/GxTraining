package Java9Features;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HTTP2_Client {
	public static void main(String[] args) {
		
		//creates a new HTTP/2 client.
		HttpClient client = HttpClient.newHttpClient();
		try {
			
			// constructs an HTTP requests
			HttpRequest req = HttpRequest.newBuilder()
							  .uri(new URI("https://jsonplaceholder.typicode.com/todos/1"))
							  .GET().build();
			
			// sends the requests and receives the response
			HttpResponse<String> resp = client.send(req, HttpResponse.BodyHandlers.ofString());
			System.out.println("Response : "+resp.body());
		} catch (URISyntaxException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
	}
}