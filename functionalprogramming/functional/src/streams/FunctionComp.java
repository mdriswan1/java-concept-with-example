package streams;

import java.util.List;
import java.util.function.Function;

public class FunctionComp {
	public static void main(String[] args) {
		List<Person> persons=List.of(
				new Person("riswan", 23,"male" , "chennai")
				,new Person("mohan", 24, "male", "tripathi"),
				new Person("ussain", 22, "male", "chennai")
				,new Person("susmitha", 22, "female", "viyasarpasi")
				,new Person("abinaya", 22, "female", "viruthachlam")
				,new Person("renga", 22, "male","pudhukottai" )
				,new Person("vasu", 24, "male", "pudhukottai")
				);
		
		Function<Person, String> getName=person->person.getName();
		Function<String, String> toUpperCase=n->n.toUpperCase();
		Function<Person, String> addSalutation =p->p.getGender().equals("male")?"Mr":"Ms";
		
		
		Function<Person, String> nameInUpperCase=getName.andThen(toUpperCase);
		
		
		Function<Person, String> nameWithSalutation =p1->addSalutation.apply(p1)+" "+nameInUpperCase.apply(p1);
		for(Person p:persons) {
			System.out.println(nameWithSalutation.apply(p));
		}
		
		
//		Function<Person, String> namewithSalutation=getName.andThen(toUpperCase).andThen(addSalutation);
		System.out.println("=====================================");
		Function<Person, String> namewithSalutation=p1->addSalutation.apply(p1)+" "+nameInUpperCase.apply(p1);
		for(Person p:persons) {
			System.out.println(namewithSalutation.apply(p));
		}
		System.out.println("=========================================");
		persons.stream()
		.map(p->(p.getGender().equals("male")?"mr":"ms")+" "+p.getName())
		.forEach(System.out::println);
	}
}
