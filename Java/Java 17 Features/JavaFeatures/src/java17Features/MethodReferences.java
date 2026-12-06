package java17Features;

//interface Reference {
//	void ref();
//}
//
//public class MethodReferences {

	// --------------- static method reference -------------------------
//	public static void SayHi() {
//		System.out.println("This is Static Method Reference");
//	}
//	
//	public static void main(String[] args) {
//		
//		Reference output = MethodReferences::SayHi;
//		output.ref();
//
//	}

	//----------------- instance method reference -----------------------
//	public void SayHi() {
//		System.out.println("This is Instance Method Reference");
//	}
//
//	public static void main(String[] args) {
//		MethodReferences methods = new MethodReferences();
//
//		Reference output = methods::SayHi;	
//		output.ref();
//	}
	
//}


//----------------------- Constructor Reference ------------------------

class Reference {
	public Reference() {
		System.out.println("This is Constructor Reference");
	}
}

interface Say {
	Reference say();
}

class MethodReferences{
	
	public static void main(String[] args) {

		Say saying = Reference::new;
		saying.say();
		
	}
}

