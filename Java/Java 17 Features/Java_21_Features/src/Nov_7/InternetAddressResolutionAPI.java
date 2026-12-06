package Nov_7;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class InternetAddressResolutionAPI {

	public static void main(String[] args) throws UnknownHostException {

		String hostName = "www.google.com";
		System.out.println(InetAddress.getByName(hostName));

		byte[] b = { 10, 3, 18, (byte) 131 };
		System.out.println(InetAddress.getByAddress(b).getCanonicalHostName());
	
		// my laptop ip address - 10.3.17.103		
		byte[] myLaptop = { 10, 3, 17, (byte) 103 };
		System.out.println(InetAddress.getByAddress(myLaptop).getCanonicalHostName());
	
	}
}
