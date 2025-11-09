package exercice1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvParser {
	public record Personne(int id, String nom, int age) {
	}

	public static List<Personne> readCsv(String path) throws IOException {
		List<Personne> personnes = new ArrayList<>();

		try (BufferedReader br = new BufferedReader(new FileReader(path))) {
			String line;
			br.readLine();

			while ((line = br.readLine()) != null) {
				String[] parts = line.split(",");
				int id = Integer.parseInt(parts[0].trim());
				String nom = parts[1].trim();
				int age = Integer.parseInt(parts[2].trim());
				personnes.add(new Personne(id, nom, age));
			}
		}
		return personnes ;
	}
}
