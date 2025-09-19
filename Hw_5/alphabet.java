import java.util.HashMap;
import java.util.Map;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.Iterator;

public class alphabet {
	private Set<Character> english_alphabet = new LinkedHashSet<Character>();
	private Map<Character, Map<Character, Character>> map = new HashMap<Character,  Map<Character, Character>>();
	
	public alphabet() {
		// do not edit this method
		fill_english_alphabet();
		fill_map();
	}
	
	private void fill_english_alphabet() {
		// do not edit this method
		for(char c : "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray()) {
		    english_alphabet.add(c);
		}
	}
	
	private void fill_map() {
		// You must use the "english_alphabet" variable in this method, to fill the "map" variable.
		// You can define 1 or 2 iterators to iterate through the set items.
		Iterator<Character> iterator = english_alphabet.iterator();

		for (Character c : english_alphabet) {
			Map<Character, Character> innerMap = new HashMap<Character, Character>();
			Iterator<Character> innerIt = english_alphabet.iterator();
			iterator = english_alphabet.iterator();
			
			char value;
			char key = innerIt.next();
			
			// next the iterator until the start letter
			while(iterator.hasNext()) {
				value = iterator.next();
				if (c == value) {
					innerMap.put(key, value);
					break;
				}
			}

			// from the start letter fill the inner map to the end of alphabet
			while(innerIt.hasNext() && iterator.hasNext()) {
				key = innerIt.next();
				value = iterator.next();
				innerMap.put(key, value);
			}	

			// take from the start of the alphabet and fill the rest of inner map
			iterator = english_alphabet.iterator();
			while(innerIt.hasNext() && iterator.hasNext()){
				value = iterator.next();
				if (value == c) {
					break;
				}
				key = innerIt.next();
				innerMap.put(key, value);
			}
			
			// put the inner map to the main map
			map.put(c, innerMap);
		}
	}

	public void print_map() {
		// do not edit this method
		System.out.println("*** Viegenere Cipher ***\n\n");
		System.out.println("    " + english_alphabet);
		System.out.print("    ------------------------------------------------------------------------------");
		for(Character k: map.keySet()) {
			System.out.print("\n" + k + " | ");
			System.out.print(map.get(k).values());
		}
		System.out.println("\n");
		
	}

	public Map get_map() {
		// return the map variable
		return map;
	}
}