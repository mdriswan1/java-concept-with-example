package higherOerderfunction;

import java.util.function.Function;

public class HigherOrderFunc {

	public static Function<String, String> createFormatter(String formatType) {
		if (formatType.equalsIgnoreCase("upper")) {
			return String::toUpperCase;
		} else if (formatType.equalsIgnoreCase("lower")) {
			return String::toLowerCase;
		} else if (formatType.equalsIgnoreCase("title")) {
			return (str) -> Character.toUpperCase(str.charAt(0)) + str.substring(1);
		} else {
			return (str) -> str;
		}
	}

	public double applyOperation(int n, Function<Integer, Double> func) {
		return func.apply(n);
	}

	public Function<Integer, Integer> multiplier(int factor) {
		return n -> n * factor;
	}

	public static void main(String[] args) {
		HigherOrderFunc h = new HigherOrderFunc();

		double x = h.applyOperation(100, (a) -> Math.sqrt(a));
		double y = h.applyOperation(100, Math::sqrt);

		double z = h.applyOperation(10, (a) -> a * 10.0);

		int mut = h.multiplier(10).apply(5);
		System.out.println(mut);
		
		
		String output=createFormatter("upper").apply("welcome to functional programming");
		System.out.println(output);

	}

}
