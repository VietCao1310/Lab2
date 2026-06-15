package fileio;


import entities.Club;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class ClubFileIO implements IFileIO<Club> {

    private static final String FILENAME = "src/fileio/clubs.txt";

    @Override
    public List<Club> load() {
        List<Club> clubs = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILENAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",\\s*");
                if (parts.length == 4) {
                    String clubID = parts[0];
                    String clubName = parts[1];
                    String sponsorBrand = parts[2];
                    double budget = Double.parseDouble(parts[3]);
                    clubs.add(new Club(clubID, clubName, sponsorBrand, budget));
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading clubs: " + e.getMessage());
        }
        return clubs;
    }

    @Override
    public void save(List<Club> clubs) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILENAME))) {
            for (Club c : clubs) {
                pw.println(c.toString());
            }
            System.out.println("Clubs saved successfully!");
        } catch (IOException e) {
            System.err.println("Error saving clubs: " + e.getMessage());
        }
    }
}
