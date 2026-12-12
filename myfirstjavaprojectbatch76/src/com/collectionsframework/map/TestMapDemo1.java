package com.collectionsframework.map;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class TestMapDemo1 {

	public static void main(String[] args) {

		Map<String, String> states = new LinkedHashMap<>();

		states.put("AP", "Andhra Pradesh");
		// Whenever the key is duplicated, the old value is replaced with new value.
		states.put("AP", "Amaravathi");

		states.put("TG", "Telangana");
		states.put("KA", "Karnataka");
		states.put("TN", "Tamil Nadu");
		states.put("MH", "Maharashtra");
		states.put("GJ", "Gujarat");
		states.put("RJ", "Rajasthan");
		states.put("UP", "Uttar Pradesh");
		states.put("MP", "Madhya Pradesh");
		states.put("AR", "Arunachal Pradesh");
		states.put(null, "Goa");
		states.put("GA", "Goa");
		states.put("AB", null);
		states.put("CD", null);

		// the previous value associated with key, or null if there was no mapping for
		// key.
		System.out.println(states.put("KL", "Kerala"));// null
		System.out.println(states.put("TG", "Hyderabad"));// Telangana
		System.out.println(states.get("TG"));// Hyderabad

		System.out.println(states.containsKey("KA"));// true
		System.out.println(states.containsValue("Kerala"));// true

		System.out.println(states.keySet());// Set --? []
		System.out.println(states.values());// Collection --> []

		Set<Entry<String, String>> entries = states.entrySet();

		for (Entry<String, String> entry : entries) {
			System.out.println(entry.getKey() + "--> " + entry.getValue());
		}

	}

}
