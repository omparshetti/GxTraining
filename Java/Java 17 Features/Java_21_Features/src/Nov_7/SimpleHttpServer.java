
// Execute this in the JDK 21

//package Nov_7;
////
//import java.io.*;
//import java.net.InetSocketAddress; 
//import com.sun.net.httpserver.*;
//import java.io.IOException
//import java.io.OutputStream
//
//public class SimpleHttpServer {
//	
//	public static void main(String[] args) {
		
		// create an HttpServer instance
//		HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);
//		server.createContext
	
	
//	}
//
//}

// Online Java Compiler
// Use this editor to write, compile and run your Java code online
//
//import java.io.*;
//import java.net.InetSocketAddress; 
//import com.sun.net.httpserver.*;
//import java.io.IOException;
//import java.io.OutputStream;
//
//class HelloWorld {
//    public static void main(String[] args) throws IOException {
//    
//    //create an HttpServer instance
//    HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);
//    
//    // create a context for a specific path and set the handler
//    server.createContext("/", new MyHandler());
//    
//    // start the server
//    server.setExecutor(null); // use the default executor
//    server.start();
//    
//    System.out.println("Server is running on port 8000");
//    }
//}
//
//class MyHandler implements HttpHandler{
//    @Override
//    public void handle(HttpExchange exchange) throws IOException
//    {
//        
//        // handle the request
//        String response = "Hello, this is a simple Http Request!";
//        exchange.sendResponseHeaders(100, response.length());
//        OutputStream os = exchange.getResponseBody();
//        os.write(response.getBytes());
//        os.close();
//    }
//}