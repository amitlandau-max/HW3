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
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { 
        Map<Character, Map<String, Integer>> counts = new HashMap<>();

        // שלב 1: ספירה
        for (Map<Character, Set<String>> dict : mapsList) {
            for (Character c : dict.keySet()) {
                if (!counts.containsKey(c)) {
                    counts.put(c, new HashMap<>());
                }
                Map<String, Integer> table = counts.get(c);
                for (String s : dict.get(c)) {
                    table.put(s, table.getOrDefault(s, 0) + 1);
                }
            }
        }

        // שלב 2: מקסימום
        Map<Character, Integer> result = new HashMap<>();
        for (Character c : counts.keySet()) {
            int max = 0;
            for (int count : counts.get(c).values()) {
                if (count > max) {
                    max = count;
                }
            }
            result.put(c, max);
        }
        return result;
    }

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { 
		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, (a, b) -> Double.compare(Math.cos(a % p), Math.cos(b % p)));		
		return result;
	}
}
