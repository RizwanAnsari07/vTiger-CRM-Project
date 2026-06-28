package generic_utility;

public class JavaUtility {
	public static int getRandomNum() {
		double db = Math.random()*10000;
		int in = (int)db;
		return in;
	}
}
