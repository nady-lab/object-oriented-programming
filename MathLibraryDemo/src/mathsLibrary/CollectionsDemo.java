package mathsLibrary;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Queue;
import java.util.ArrayDeque;

public class CollectionsDemo {
	public static void main(String[] args) {
		String s1 = "Apple";
		String s2 = "Banana";
		String s3 = "Cherry";
		String s4 = "Apple"; // duplicate
		
		ArrayList<String> list = new ArrayList<String>();
		list.add(s1);
		list.add(s2);
		list.add(s3);
		list.add(s4);		
		System.out.println("List contains Banana: " + list.contains(s2));
	
		
		HashSet<String> set = new HashSet<String>();
		set.add(s1);
		set.add(s2);
		set.add(s3);
		set.add(s4);
		System.out.println("Set contains Banana: " + set.contains(s2));
	
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("1", s1);
		map.put("2", s2);
		map.put("3", s3);
		map.put("4", s4);
		System.out.println("Map contains: " + map.get("2"));
		System.out.println("Map contains key 2: " + map.containsKey("2"));
		
		Queue<String> queue = new ArrayDeque<String>();
		queue.offer(s1);
		queue.offer(s2);
		queue.offer(s3);
		queue.offer(s4);
		System.out.println("Queue contains: " + queue.peek());
		queue.poll();
		System.out.println("Queue contains: " + queue.poll());
	}
}
