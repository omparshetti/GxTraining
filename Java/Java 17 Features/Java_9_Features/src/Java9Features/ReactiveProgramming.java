package Java9Features;

import java.util.concurrent.Flow.Subscriber;
import java.util.concurrent.Flow.Subscription;
import java.util.concurrent.SubmissionPublisher;

public class ReactiveProgramming {

	@SuppressWarnings("unchecked")
	public static void main(String[] args) {

		// publisher
		SubmissionPublisher<String> publisher = new SubmissionPublisher<>();

		Subscriber<String> subscriber = (Subscriber<String>) new ReactiveProgramming();

		publisher.subscribe(subscriber);
		publisher.submit("Hii");
	}

}
