package training;

public class Switch3 {
	public static void main(String[] args) {
		String day="mon";
		switch (day) {
		case "mon","tue","wed","thu","fri":
			System.out.println("week day");
			break;
		case "sat","sun":
			System.out.println("week of");
			break;
		default:
			System.out.println("invalid");
			break;
		}
	}
}
