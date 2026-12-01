package advent2026;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class MainBase {
	long total = 0;
	long total2 = 0;
	
	private void execute() {
		phase();
	}

	private void phase() {
		BufferedReader reader;

		try {
			reader = new BufferedReader(new FileReader("inputX_simple.txt"));
			String line = reader.readLine();
			processLine(line);

			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println(total);
		System.out.println(total2);
	}

	private void processLine(String line) {

	}
	
	

	public static void main(String[] args) {
		long start = System.currentTimeMillis();
		new MainBase().execute();
		System.out.println((System.currentTimeMillis() - start) + "ms");
	}
}
