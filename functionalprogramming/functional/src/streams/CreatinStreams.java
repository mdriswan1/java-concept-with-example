package streams;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class CreatinStreams {
	public static void main(String[] args) {
		List<String> names=List.of("rajesh","babu","jagan");
		Stream<String> stream1=names.stream();
		Stream<String> parallel=names.parallelStream();
		
		//2
		String[]arr= {"rajesh","babu","jagan"};
		Stream<String> stream2=Arrays.stream(arr);
		
		int[]number= {1,2,3,4,5};
		IntStream numStream=Arrays.stream(number);
		double[] db1= {1.0,2.0,4.0,5.4};
		
		DoubleStream dbnum=Arrays.stream(db1);
		
		Stream<Integer> stream3=Stream.of(1,2,3,4,5);
		Stream<String> empty=Stream.empty();
		
		
		Stream.Builder<String> builder=Stream.builder();
		builder.add("a");
		builder.add("b");
		builder.add("c");
		builder.add("d");
		builder.add("d").add("e").add("f");
		
		Stream<String> stream4=builder.build();
		
		Stream<Integer> stream5=Stream.iterate(1, n->n+1).limit(10);
		
		Stream<Double> stream6=Stream.generate(Math::random).limit(5);
		
		
		try {
			Stream<String> stream7=Files.lines(Path.of("data.txt"));
		}catch (IOException e) {
			System.out.println(e.getMessage());
			// TODO: handle exception
		}
		
	}
}
