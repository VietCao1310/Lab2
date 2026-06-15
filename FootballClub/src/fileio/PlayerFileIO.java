package fileio;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import entities.Player;
import entities.Position;

public class PlayerFileIO implements IFileIO<Player> {

    private static final String FILENAME = "src/fileio/players.txt";

    @Override
    public List<Player> load() {
        List<Player> players = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILENAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",\\s*");
                if (parts.length == 5) {
                    String playerID = parts[0];
                    String clubID = parts[1];
                    String playerName = parts[2];
                    Position position = Position.fromString(parts[3]);
                    int shirtNumber = Integer.parseInt(parts[4]);
                    players.add(new Player(playerID, clubID, playerName, position, shirtNumber));
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading players: " + e.getMessage());
        }
        return players;
    }

    @Override
    public void save(List<Player> players) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILENAME))) {
            for (Player p : players) {
                pw.println(p.toString());
            }
            System.out.println("Players saved successfully!");
        } catch (IOException e) {
            System.err.println("Error saving players: " + e.getMessage());
        }
    }
}
