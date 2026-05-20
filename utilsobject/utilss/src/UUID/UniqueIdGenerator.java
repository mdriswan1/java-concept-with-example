package UUID;

import java.util.UUID;

public class UniqueIdGenerator {
	public static void main(String[] args) {
		UUID id = UUID.randomUUID();
		System.out.println("Gnerated UUID :" + id);
		String uniqueid = UUID.randomUUID().toString();
		System.out.println("unique :" + uniqueid);
	}
}
