package October_24;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HTTPClient2 {

	public void httpClientDemo() {
		HttpClient client = HttpClient.newHttpClient();
		try {
			
			// constructs an HTTP requests
			HttpRequest req = HttpRequest.newBuilder()
							  .uri(new URI("https://jsonplaceholder.typicode.com/todos/1"))
							  .GET().build();
			
			// sends the requests and receives the response
			HttpResponse<String> resp = client.send(req,
					HttpResponse.BodyHandlers.ofString());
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
