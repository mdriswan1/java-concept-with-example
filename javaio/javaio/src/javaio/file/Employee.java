package javaio.file;

 record Employee(String name,int sal) {
	Employee{
		if(sal<0) {
			sal=0;
		}
	}
}
