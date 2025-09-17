package apps;

import java.util.Arrays;
import java.util.List;

import model.Table;
import tables.SymbolTable;

public class Sandbox {
	public static void main(String[] args) {

		Table example1 = new SymbolTable("common_animals", List.of("name", "class", "family", "domesticated"));
		example1.put("dog", List.of("mammal", "canine", true));
		example1.put("cat", List.of("mammal", "feline", true));
		example1.put("wolf", List.of("mammal", "canine", false));
		example1.put("fox", Arrays.asList("mammal", "vulpine", null));
		example1.put("owl", Arrays.asList("bird", null, false));
		System.out.println(example1);

		Table example2 = new SymbolTable("reaser_courses_fa25", List.of("title", "subject", "number", "credits", "offerings"));
		example2.put("File & Data Structures", List.of("CS", "210", 4, "Yearly FA/SP/SU"));
		example2.put("Principles of Programming Languages", List.of("CS", "310", 3, "Yearly FA/SP"));
		example2.put("Discrete Mathematics", List.of("CS", "220", 3, "Yearly FA/SP/SU"));
		example2.put("Teaching Practicum", Arrays.asList("CSEE", "490", "1 to 3", "As needed"));
		example2.put("Social Deduction Games", Arrays.asList("HONR", "206a", 3, "1 year only FA/SP"));
		System.out.println(example2);
	}
}
