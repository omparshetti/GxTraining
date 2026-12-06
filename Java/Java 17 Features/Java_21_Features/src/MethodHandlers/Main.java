package MethodHandlers;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public class Main {

	public static void main(String[] args) throws Throwable {
		
//		ServiceClass testClass = new ServiceClass();
//		MethodHandles.Lookup lookup = MethodHandles.privateLookupIn(ServiceClass.class, MethodHandles.lookup());
//		MethodType mt = MethodType.methodType(void.class);
//		MethodHandle methodHandler = lookup.findVirtual(ServiceClass.class, "invokeInstanceMethod", mt);
//		System.out.println(methodHandler.invoke(testClass));

		MethodHandles.Lookup lookup = MethodHandles.lookup();
		MethodType mt = MethodType.methodType(void.class, String.class, int.class);
		MethodHandle methodHandler = lookup.findConstructor(ServiceClass.class, mt);
		System.out.println(methodHandler.invoke());

		
	}

}
