package Sep_11;

public class Q5_GalaxE {

	public String GetEmployee() {

		return "Hi! This is Om from Galaxe";
	}
}

// Inheritance - Avaitor class inherits the properties of the Q5_GalaxE class
class Avaitor extends Q5_GalaxE {

	@Override
	public String GetEmployee() {
		return "Hi! This is Om from Avaitor";
	}
}

// Inheritance
class Voyager extends Q5_GalaxE{
	
	@Override
	public String GetEmployee() {
		return "Hi! This is Om from Voyager";
	}
}
