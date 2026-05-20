package functionalprog.basic;
interface ConcateName{
	void Concat(String s1,String s2);
}
public class CheckedException {
	public static void main(String[] args) {
		ConcateName fullName=(s1,s2)->System.out.println(s1.toUpperCase()+" "+s2.toUpperCase());
		
		try {
			fullName.Concat("john", "cena");
			
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		
		ConcateName fullName2=(s1,s2)->{
			try {
				System.out.println(s1.toLowerCase()+" "+s2.toLowerCase());
			}catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		};
		
		
		fullName2.Concat("riswan","mohamed");
	}
}
