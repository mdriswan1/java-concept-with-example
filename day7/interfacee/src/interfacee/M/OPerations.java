package interfacee.M;

import java.lang.annotation.Annotation;
@SecureCard
public class OPerations{
	void method1() {
		System.out.println("testing");
		OPerations op=new  OPerations();
		if(op.getClass().isAnnotationPresent(SecureCard.class)) {
			System.out.println("secured card verified proccessing payment");
		}else {
			System.out.println("unsecured card verified .processing payment");
		}
	}


}
