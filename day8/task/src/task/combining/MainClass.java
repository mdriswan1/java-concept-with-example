package task.combining;

import task.combining.AppSetting.Builders;

public class MainClass {
	public static void main(String[] args) {
		AppSetting b=new Builders().fontSize("12px").language("english").theme("black").build();
		AppSetting b2=new Builders().fontSize("12px").language("tamil").theme("black").build();
		System.out.println(b);
		System.out.println(b2);
	}
}
