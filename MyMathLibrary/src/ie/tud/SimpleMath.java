package ie.tud;

public class SimpleMath {
	/**
	 * adds the two parameters
	 * @param a
	 * @param b
	 * @return a + b
	 */
	public static int add(int a, int b) { return a + b; }
	
	/**
	 * subtracs the two parameters
	 * @param a
	 * @param b
	 * @return
	 */
	public static int subtract (int a, int b) { return a - b; }
	
	public static int square(int x) { return x * x; }
	public static double half(double x) { return x / 2; }
	public static boolean isEven(int x) { return x % 2 == 0; }
	
	public static int divide(int a, int b) {
		if (b == 0) {
			throw new IllegalArgumentException("b is 0");
		}
		return a / b;
	}
}
