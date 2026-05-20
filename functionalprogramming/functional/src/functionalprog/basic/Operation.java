package functionalprog.basic;
@FunctionalInterface
public interface Operation {
	int perform(int a,int b);
	
	default void perform() {
		System.out.println("hai");
	}
}
