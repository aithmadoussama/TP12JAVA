package exercice1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class TextWriter {

    public static void copyWithSummary(String src, String dest) throws IOException {
        try (
            BufferedReader br = new BufferedReader(new FileReader(src));
            PrintWriter bw = new PrintWriter(new FileWriter(dest))
        ) {
            String line;
            int count = 0;

            while ((line = br.readLine()) != null) {
                bw.println(line); 
                count++;
            }

            bw.println();
            bw.println("Nombre total de lignes copiées : " + count);
        }
    }
}
