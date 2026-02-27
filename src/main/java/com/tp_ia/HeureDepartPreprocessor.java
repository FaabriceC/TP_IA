package com.tp_ia;

import java.io.*;
import java.nio.file.Path;

public class HeureDepartPreprocessor {

    public static void convertPreprocessor(Path input, Path output) {
        try (
            BufferedReader reader = new BufferedReader(new FileReader(input.toFile()));
            PrintWriter writer = new PrintWriter(new FileWriter(output.toFile()))
        ) {
            String headerLine = reader.readLine();
            if (headerLine == null) return;

            String newHeader = headerLine.replace("heure_depart,", "heure_depart,heure_decimal,");
            writer.println(newHeader);

            String line;
            while ((line = reader.readLine()) != null) {
                String[] cols = line.split(",");
                if (cols.length < 7) continue;

                String heureDepart = cols[1].trim();
                double heureDecimale = convertirHeure(heureDepart);

                StringBuilder sb = new StringBuilder();
                sb.append(cols[0]).append(",");
                sb.append(cols[1]).append(",");
                sb.append(heureDecimale).append(",");
                sb.append(cols[2]).append(",");
                sb.append(cols[3]).append(",");
                sb.append(cols[4]).append(",");
                sb.append(cols[5]).append(",");
                sb.append(cols[6]);
                writer.println(sb.toString());
            }
        } catch (IOException e) {
            throw new RuntimeException("Erreur lors de la conversion du fichier CSV : " + e.getMessage(), e);
        }
    }

    private static double convertirHeure(String heure) {
        String[] parts = heure.split(":");
        int heures = Integer.parseInt(parts[0]);
        int minutes = Integer.parseInt(parts[1]);
        return heures + minutes / 60.0;
    }
}
