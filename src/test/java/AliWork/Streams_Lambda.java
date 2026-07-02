package AliWork;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.common.collect.Streams;

public class Streams_Lambda {

	public static void main(String[] args) {
		
		//One Way to get count
		ArrayList<String> namelist = new ArrayList();
		namelist.add("Juni"); namelist.add("Jack"); namelist.add("Mashood"); namelist.add("Saqib");
		
		int count = 0;
		
		for(int i =0; i<namelist.size(); i ++) {
			
			String x = namelist.get(i);
			
			if(x.startsWith("J")){
				
				count++;
			}
		}
		System.out.println(" This is for loop " +count);
		
//StreamFilter();
		//StreamMap();
collectmethod();
		
	}
	@Test
	public static void StreamFilter() {
		ArrayList<String> namelist = new ArrayList();
		namelist.add("Juni"); namelist.add("Jack"); namelist.add("Mashood"); namelist.add("Saqib");
		
		long c = namelist.stream().filter(s->s.startsWith("J")).count();
		//System.out.println(namelist);
		System.out.println(c);
		
//		Long x = Stream.of("Ali","Raza","Ali","Akbar").filter(s->{
//					
//			s.startsWith("A");
//		return true;
//		}).count();
				 
		Long x = Stream.of("Ali","Raza","Ali","Akbar").filter(s->
			
			s.startsWith("A"))
		.count();
		
		System.out.println(x);
		
		namelist.stream().filter(s->s.length()>3).forEach(s->System.out.println(s));
		
		namelist.stream().filter(s->s.length()>3).limit(1).forEach(s->System.out.println(s));
		
		
		
	}
	public static void StreamMap() {
		//Stream.of("Ali","Raza","naqvi","Akbar").filter(s->s.endsWith("i")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		
		//System.out.println("New Method now");
		
	//	Stream.of("Ali","Raza","naqvi","Akbar").filter(s->s.startsWith("A")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		
		
		//Merge two arrays
		ArrayList<String> List1 = new ArrayList();
		List1.add("Juni"); List1.add("Jack"); List1.add("Mashood"); List1.add("Saqib");
		
		List<String> List2 = Arrays.asList("Bukhari", "Kami", "Shah");
		
		Stream<String> streamconcat = Streams.concat(List1.stream(), List2.stream());
		
		//Print all stream
		streamconcat.sorted().forEach(s->System.out.println(s));
		
		//Any match
		Stream<String> streamconcat2 = Streams.concat(List1.stream(), List2.stream());
		boolean x =streamconcat2.anyMatch(s->s.equalsIgnoreCase("Juni"));
		System.out.println(x);
		Assert.assertTrue(x);
		
	}
		public static void collectmethod()
		{
			
			List<String> listing = Stream.of("Ali","Raza","naqvi","Akbar").filter(s->s.startsWith("A")).sorted()
			.map(s->s.toUpperCase()).collect(Collectors.toList());
			
			System.out.println(listing);
			
			
			
		}
		
		
		
		
		
		
	}
