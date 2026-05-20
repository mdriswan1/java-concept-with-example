package taskday2;

public class LocalVariable {
	public static void main(String[] args) {
		var discount=5.5;
		var total_items=100;
		System.out.println(((Object)discount).getClass().getSimpleName());
		System.out.println(((Object)total_items).getClass().getSimpleName());
		discount=200;
		System.out.println(discount);
//		discount="mohamed riswan"; we cannot change to String because which type of varible was assign first that datatype to be assign to the variable
		
	}
}
