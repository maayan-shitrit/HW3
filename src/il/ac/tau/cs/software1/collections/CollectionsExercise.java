package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		
		Map<Character, Map<String, Integer>> aux = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList) {

			for (char c : dict.keySet()) {
				if (!aux.containsKey(c)) {
					 aux.put(c, new HashMap<>());
				}
				for (String s : dict.get(c)) {
					 Map<String, Integer> counts = aux.get(c);
					 if (counts.containsKey(s)) {
						counts.put(s, counts.get(s) + 1);
					 }
					 else {
						counts.put(s, 1);
					 }

				}
			}
		}

		Map<Character, Integer> result = new HashMap<>();
		for (char key : aux.keySet()) {
			int max = 0;
			for (int count : aux.get(key).values()) {
				if (count > max) max = count;
			}
			result.put(key, max);
		}

		return result;
		
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, (x,y) -> Double.compare(Math.cos(x % p), Math.cos(y % p)));
		return result;
	}
}
