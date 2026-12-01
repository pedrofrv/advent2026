package advent2026;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class Main1 {
	Map<Integer, Integer> ids = new HashMap<Integer, Integer>();
	
	
	private void execute() {
		phase(1);
		phase(2);
	}

	private void phase(int phase) {
		BufferedReader reader;
		ids = new HashMap<Integer, Integer>();
		try {
			reader = new BufferedReader(new FileReader("input1.txt"));
			String line = reader.readLine();

			while (line != null) {
				// read next line
				//System.out.println(line);
				processLine(line);
				line = reader.readLine();
				
			}

			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		System.out.println(ids);
		long total = 0;
		if(phase == 1) 
			total = getMax() * getMax() *getMax();
		else
			total = getMin() * getMin()*getMin();
		
		System.out.println(total);


	}

	private void processLine(String line) {
		int id = Integer.parseInt(line);
		if(ids.containsKey(id)) {
			int value = ids.get(id);
			ids.replace(id, ++value);
		} else {
			ids.put(id,1);
		}
	}
	
	private int getMax() {
		Iterator<Entry<Integer, Integer>> iterator = ids.entrySet().iterator();
		int max = 0;
		int maxid = -1;
		while(iterator.hasNext()) {
			Entry<Integer, Integer> next = iterator.next();
			if(next.getValue()>=max) {
				maxid = next.getKey();
				max = next.getValue(); 
			}
		}
		if(maxid!=-1) {
			ids.remove(maxid);
		}
		return maxid;
	}
	
	private int getMin() {
		Iterator<Entry<Integer, Integer>> iterator = ids.entrySet().iterator();
		int min = Integer.MAX_VALUE;
		int minid = -1;
		while(iterator.hasNext()) {
			Entry<Integer, Integer> next = iterator.next();
			if(next.getValue()<=min) {
				minid = next.getKey();
				min = next.getValue(); 
			}
		}
		if(minid!=-1) {
			ids.remove(minid);
		}
		System.out.println(minid);
		return minid;
	}

	public static void main(String[] args) {
		long start = System.currentTimeMillis();
		new Main1().execute();
		System.out.println((System.currentTimeMillis() - start) + "ms");
	}
}
