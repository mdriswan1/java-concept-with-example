package streams;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class ReturnCollectors {
	public static void main(String[] args) {
		
		List<Person> persons=List.of(new Person("riswan", 23,"male" , "chennai")
				,new Person("mohan", 24, "male", "tripathi"),
				new Person("ussain", 22, "male", "chennai")
				,new Person("susmitha", 22, "female", "viyasarpasi")
				,new Person("abinaya", 22, "female", "viruthachlam")
				,new Person("renga", 22, "male","pudhukottai" )
				,new Person("vasu", 24, "male", "pudhukottai"));
		
		Set<String> personsinchennai=persons.stream()
				.filter(p->p.getCity().equals("chennai"))
				.map(p->p.getName())
				.collect(Collectors.toSet());
		System.out.println(personsinchennai);
		
		Map<String, List<Person>> grouped=
				persons.stream().collect(Collectors.groupingBy(Person::getCity));
		
		
		System.out.println(grouped);
		
		Map<String, Long> genderCount=
				persons.stream()
				.collect(Collectors.groupingBy(Person::getGender,Collectors.counting()));
		
		System.out.println(genderCount);
		
		
		Optional<String> optName=persons.stream()
				.map(p->p.getName())
				.collect(Collectors.maxBy(String::compareTo));
		
		optName.ifPresent(s->System.out.println("person : "+s));
		
		
		
		
		Map<String, List<String>> personCity=persons.stream()
				.collect(Collectors.groupingBy(Person::getCity,Collectors.mapping(Person::getName, Collectors.toList())));
		System.out.println(personCity);
	}
}
