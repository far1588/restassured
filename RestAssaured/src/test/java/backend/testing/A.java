package backend.testing;

public class A {
public static void given() {
	System.out.println("execute givern mtd");
}

public static void when() {
	System.out.println("execute when mtd");
}
public static void then() {
	System.out.println("execute then mtd");
}
public static A a() {
	System.out.println("execute then mtd");
	return new A();
}
public static A b() {
	System.out.println("execute then mtd");
	return new A();
}
public static A c() {
	System.out.println("execute then mtd");
	return new A();
}
}
