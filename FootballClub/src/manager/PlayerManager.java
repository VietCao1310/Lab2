package manager;

import java.util.ArrayList;
import java.util.List;
import entities.Player;
import entities.Position;
import utils.Validator;

public class PlayerManager {
    private List<Player> players;

    public PlayerManager(List<Player> players) {
        this.players = players != null ? players : new ArrayList<>();
    }

    public List<Player> list() {
        return players;
    }

    public Player search(String id) {
        for (Player p : players) {
            if (p.getPlayerID().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    public boolean add(Player player) {
        if (!Validator.isValidPlayerID(player.getPlayerID())) return false;
        if (search(player.getPlayerID()) != null) return false;
        // check shirt number uniqueness in same club
        for (Player p : players) {
            if (p.getClubID().equalsIgnoreCase(player.getClubID()) &&
                p.getShirtNumber() == player.getShirtNumber()) {
                return false;
            }
        }
        players.add(player);
        return true;
    }

    public boolean update(String id, Player newPlayer) {
        Player existing = search(id);
        if (existing == null) return false;
        // check shirt number uniqueness if changed
        for (Player p : players) {
            if (!p.getPlayerID().equalsIgnoreCase(id) &&
                p.getClubID().equalsIgnoreCase(newPlayer.getClubID()) &&
                p.getShirtNumber() == newPlayer.getShirtNumber()) {
                return false;
            }
        }
        existing.setPlayerName(newPlayer.getPlayerName());
        existing.setPosition(newPlayer.getPosition());
        existing.setShirtNumber(newPlayer.getShirtNumber());
        return true;
    }

    public boolean remove(String id) {
        Player existing = search(id);
        if (existing == null) return false;
        players.remove(existing);
        return true;
    }

    public List<Player> filterByPosition(Position pos) {
        List<Player> result = new ArrayList<>();
        for (Player p : players) {
            if (p.getPosition() == pos) {
                result.add(p);
            }
        }
        return result;
    }

    public List<Player> listSortedByClubAndShirt() {
        List<Player> sorted = new ArrayList<>(players);
        sorted.sort((p1, p2) -> {
            int clubCompare = p1.getClubID().compareToIgnoreCase(p2.getClubID());
            if (clubCompare != 0) return clubCompare;
            return Integer.compare(p1.getShirtNumber(), p2.getShirtNumber());
        });
        return sorted;
    }
}
