package exercice1;

import java.io.IOException;
import java.util.List;

import exercice1.CsvParser.Personne;

public class Test {

	public static void main(String[] args) {
		try {
			System.out.println("=== Lecture input.txt ===");
			TextReader.readLines("input.txt");

			System.out.println("\n=== Copie avec résumé ===");
			TextWriter.copyWithSummary("input.txt", "output.txt");
			
			System.out.println("=== data.csv ===");

			List<Personne> all = CsvParser.readCsv("data.csv");
			for (Personne p : all) {
				System.out.println(p);
			}

		} catch (IOException e) {
			System.out.println();
		}
	}
}
