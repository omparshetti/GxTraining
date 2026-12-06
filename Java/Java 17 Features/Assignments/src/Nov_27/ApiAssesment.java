package Nov_27;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.CompletableFuture;

public class ApiAssesment {

	private static final HttpClient client = HttpClient.newHttpClient();

	public static String fetchUserData(String userId) throws IOException, InterruptedException, UserNotFoundException {

		HttpRequest request = HttpRequest.newBuilder()
				.uri(URI.create("https://jsonplaceholder.typicode.com/users/" + userId)).GET().build();
		HttpResponse<String> response = client.send(request, BodyHandlers.ofString());

		if (response.statusCode() == 404) {
			throw new UserNotFoundException("Invalid userId! User not found!...");

		}

		return response.body();

	}

	public static String createPost(String userId, String title, String body) throws IOException, InterruptedException {

		String json = "{\"userId\":\"%s\", \"title\":\"%s\", \"body\":\"%s\"}".formatted(userId, title, body);
		HttpRequest request = HttpRequest.newBuilder().uri(URI.create("https://jsonplaceholder.typicode.com/posts"))
				.header("Content-Type", "application/json").POST(HttpRequest.BodyPublishers.ofString(json)).build();

		HttpResponse<String> response = client.send(request, BodyHandlers.ofString());

		return response.body();

	}

	public static CompletableFuture<List<String>> fetchPostsAsync() {

		HttpRequest request = HttpRequest.newBuilder().uri(URI.create("https://jsonplaceholder.typicode.com/posts"))
				.GET().build();

		return client.sendAsync(request, BodyHandlers.ofString()).thenApply(HttpResponse::body)
				.thenApply(body -> List.of(body.split("\n")));
	}

	public static boolean deletePost(String postId) throws IOException, InterruptedException {

		HttpRequest request = HttpRequest.newBuilder()
				.uri(URI.create("https://jsonplaceholder.typicode.com/posts/" + postId)).DELETE().build();

		HttpResponse<Void> response = client.send(request, BodyHandlers.discarding());

		return response.statusCode() == 200 || response.statusCode() == 204;

	}



	public static void main(String[] args) throws IOException, InterruptedException, UserNotFoundException {

		try (Scanner sc = new Scanner(System.in)) {
			
			//		Fetching data --------------->
					System.out.println("---------Fetching Records---------");
					System.out.println("Enter the usedId to fetch data : ");
					String userId = sc.next();
			
					try {
						System.out.println(fetchUserData(userId));
					} catch (IOException | InterruptedException | UserNotFoundException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
			
					Thread.sleep(1500);
			
					// creating posts --------------->
					System.out.println("---------Creating Posts---------");
					System.out.println("Enter userId : ");
					String createUserId = sc.next();
			
					System.out.println("Enter Title : ");
					String createTitle = sc.next();
			
					System.out.println("Enter Body : ");
					String createBody = sc.next();
			
					System.out.println(createPost(createUserId, createTitle, createBody));
			
					Thread.sleep(1500);
			
					// Deleting post -------------->
					System.out.println("---------Deleting Post---------");
					System.out.println("Enter PostId to delete : ");
					String postId = sc.next();
					deletePost(postId);
					System.out.println("PostId " + postId + " Deleted");
			
					Thread.sleep(1500);
			
					System.out.println("Do you want to fetch async data? 1.Yes 2.No");
					int choice = sc.nextInt();
			
					if (choice == 1) {
						// Asynchronous Fetch (Async GET Request) ------------->
						System.out.println("---------Fetching Async Data---------");
						Thread.sleep(1000);
						System.out.println("Fetching Async Data : ");
						fetchPostsAsync().thenAccept(posts -> posts.forEach(System.out::println)).join();
			
					} else {
						System.out.println("Exited Successfully");
					}
		}

	}
}
// Exception Handling
class UserNotFoundException extends Exception {

	private static final long serialVersionUID = 1L;

	public UserNotFoundException(String message) {
		super(message);
	}
}