
import entities.Club;
import entities.Player;
import entities.Position;
import fileio.ClubFileIO;
import fileio.PlayerFileIO;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import manager.ClubManager;
import manager.PlayerManager;
import ui.View;
import utils.Validator;

public class main {
    
    private final ClubManager clubsManager = new ClubManager(new ClubFileIO().load());   // manager club
    private final PlayerManager playersManager = new PlayerManager(new PlayerFileIO().load()); // manager player
    private final View view = new View(new Scanner(System.in));   // scanner + view
    private boolean isChanged = false;                           

    public static void main(String[] args) {
        main main = new main();
        main.run();
    }
    
    private void run() {
        while (true) {
            int choice = view.showMainMenu();
            switch (choice) {
                case 1:
                    listClubs();
                    break;
                case 2:
                    addClub();
                    break;
                case 3:
                    searchClub();
                    break;
                case 4:
                    updateClub();
                    break;
                case 5:
                    filterClubs();
                    break;
                case 6:
                    listPlayers();
                    break;
                case 7:
                    searchPlayerByName();
                    break;
                case 8:
                    addPlayer();
                    break;
                case 9:
                    removePlayer();
                    break;
                case 10:
                    updatePlayer();
                    break;
                case 11:
                    filterPlayers();
                    break;
                case 12:
                    saveData();
                    break;
                case 13:
                    loadData();
                    break;
                case 14:
                    exit();
                    break;
                default:
                    view.showMessage("Invalid choice!");
            }

        }
    }
    
    
    // ====== CLUB METHODS ======
    private void listClubs() {
        showTableClubs(clubsManager.list());
    }

    private void addClub() {
        String id;
        while(true) {
            id = view.readString("Enter Club ID: ");
            if(Validator.isValidClubID(id)) {
                if(clubsManager.search(id) == null) {
                    break;
                }
                view.showMessage("ID already exists!");
            } else {
                view.showMessage("Invalid ID format (CL-xxxx)!");
            }
        }
        
        String name = view.readString("Enter Name: ");
        while(!Validator.isValidClubName(name)) {
            name = view.readString("Invalid! Name cannot be empty: ");
        }
        
        String sBrand = view.readString("Enter Sponsor Brand: ");
        while(!Validator.isValidSponsorBrand(sBrand)) {
            sBrand = view.readString("Invalid! Sponsor Brand cannot be empty: ");
        }
        
        double budget = view.readDouble("Enter Budget: ");
        while (!Validator.isValidBudget(budget)) {
            budget = view.readDouble("Invalid! Budget must be a positive real number: ");
        }
        
        clubsManager.add(new Club(id, name, sBrand, budget));
        isChanged = true;
        view.showMessage("Add Club successful!");
    }

    private void searchClub() {
        String id = view.readString("Enter Club ID: ");
        Club c = clubsManager.search(id);
        if (c != null) {
            List<Club> oneClub = new ArrayList<>();
            oneClub.add(c);
            showTableClubs(oneClub);
        } else {
            view.showMessage("Club does not exist.");
        }
    }

    private void updateClub() {
        String id = view.readString("Enter Club ID to update: ");
        Club c = clubsManager.search(id);
        if(c == null) {
            view.showMessage("This club does not exist!");
            return;
        }
        
        String name = view.readStringAllowEmpty("New Club Name (Current: "+c.getClubName()+"): ");
        if(!name.isEmpty()) {
            while(!Validator.isValidClubName(name)) {
                name = view.readString("Invalid! Club Name cannot be empty (or Enter to skip): ");
                if(name.isEmpty()) {
                    break;
                }
            }
            if(!name.isEmpty()) {
                c.setClubName(name);
            }
        }
        
        String sBrand = view.readStringAllowEmpty("New sponsor brand (Current: "+c.getSponsorBrand()+"): ");
        if(!sBrand.isEmpty()) {
            while(!Validator.isValidSponsorBrand(sBrand)) {
                sBrand = view.readString("Invalid! Cannot be empty: ");
                if(sBrand.isEmpty()) {
                    break;
                }
            }
            if(!sBrand.isEmpty()) {
                c.setSponsorBrand(sBrand);
            }
        }
        
        String budgetStr = view.readStringAllowEmpty("New Budget (Current: " + c.getBudget() + "): ");
        if (!budgetStr.isEmpty()) {
            try {
                double budget = Double.parseDouble(budgetStr);
                if (Validator.isValidBudget(budget)) {
                    c.setBudget(budget);
                } else {
                    view.showMessage("Budget must be positive, skipped.");
                }
            } catch (NumberFormatException e) {
                view.showMessage("Invalid number format, skipped.");
            }
        }
        
        isChanged = true;
        view.showMessage("Update successful!");

    }

    private void filterClubs() {
        double max = view.readDouble("Enter max budget: ");
        showTableClubs(clubsManager.filterByBudget(max));
    }

    // ====== PLAYER METHODS ======
    private void listPlayers() {
        showTablePlayers(playersManager.listSortedByClubAndShirt());
    }

    private void searchPlayerByName() {
        String keyword = view.readString("Enter partial player name: ").toLowerCase();
        List<Player> result = new java.util.ArrayList<>();
        for (Player p : playersManager.list()) {
            if (p.getPlayerName().toLowerCase().contains(keyword)) {
                result.add(p);
            }
        }
        if (result.isEmpty()) {
            view.showMessage("Player does not exist.");
        } else {
            showTablePlayers(result);
        }
    }


    private void addPlayer() {
        String id = view.readString("Enter Player ID: ");
        String clubID = view.readString("Enter Club ID: ");
        String name = view.readString("Enter Player Name: ");
        Position pos = Position.fromString(view.readString("Enter Position: "));
        int shirt = (int) view.readDouble("Enter Shirt Number: ");
        boolean ok = playersManager.add(new Player(id, clubID, name, pos, shirt));
        if (ok) {
            view.showMessage("Player added successfully.");
            isChanged = true;
        } else {
            view.showMessage("Player already exists or invalid data.");
        }
    }

    private void removePlayer() {
        String id = view.readString("Enter Player ID to remove: ");
        boolean ok = playersManager.remove(id);
        if (ok) {
            view.showMessage("Player removed successfully.");
            isChanged = true;
        } else {
            view.showMessage("Player does not exist.");
        }
    }

    private void updatePlayer() {
        String id = view.readString("Enter Player ID to update: ");
        String name = view.readString("Enter new Player Name: ");
        Position pos = Position.fromString(view.readString("Enter new Position: "));
        int shirt = (int) view.readDouble("Enter new Shirt Number: ");
        boolean ok = playersManager.update(id, new Player(id, "", name, pos, shirt));
        if (ok) {
            view.showMessage("Player updated successfully.");
            isChanged = true;
        } else {
            view.showMessage("Player does not exist or shirt number conflict.");
        }
    }

    private void filterPlayers() {
        String posStr = view.readString("Enter Position (Goalkeeper, Defender, Midfielder, Forward, Winger): ");
        Position pos = null;
        try {
            pos = Position.valueOf(posStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            // invalid pos
            view.showMessage("Invalid position!");
            return;
        }

        List<Player> result = new ArrayList<>();
        for (Player p : playersManager.list()) {
            if (p.getPosition() == pos) {
                result.add(p);
            }
        }

        if (result.isEmpty()) {
            view.showMessage("No players found for position: " + posStr);
        } else {
            showTablePlayers(result);
        }
    }

    // ====== FILE METHODS ======
    private void saveData() {
        new ClubFileIO().save(clubsManager.list());
        new PlayerFileIO().save(playersManager.list());
        isChanged = false;
        view.showMessage("Data saved successfully.");
    }

    private void loadData() {
        // create fileIO
        ClubFileIO clubFileIO = new ClubFileIO();
        PlayerFileIO playerFileIO = new PlayerFileIO();

        // load new data to another list
        List<Club> newClubs = clubFileIO.load();
        List<Player> newPlayers = playerFileIO.load();

        // check null
        if (newClubs == null || newPlayers == null) {
            view.showMessage("Load data failed!");
            return;
        }

        // Validate clubs
        for (Club c : newClubs) {
            if (!Validator.isValidClubID(c.getClubId())
                || !Validator.isValidClubName(c.getClubName())
                || !Validator.isValidSponsorBrand(c.getSponsorBrand())
                || !Validator.isValidBudget(c.getBudget())) {
                view.showMessage("Load data failed!");
                return;
            }
        }

        // Validate players
        for (Player p : newPlayers) {
            if (!Validator.isValidPlayerID(p.getPlayerID())
                || clubsManager.search(p.getClubID()) == null // club phải tồn tại
                || !Validator.isValidPlayerName(p.getPlayerName())
                || p.getPosition() == null
                || p.getShirtNumber() <= 0) {
                view.showMessage("Load data failed!");
                return;
            }
        }

        // if valid clear and load 
        clubsManager.list().clear();
        clubsManager.list().addAll(newClubs);

        playersManager.list().clear();
        playersManager.list().addAll(newPlayers);

        isChanged = false;
        view.showMessage("Load data successfully!");
    }


    private void exit() {
        if (isChanged) {
            String confirm = view.readString("WARNING!! Unsaved changes. Save before exiting? (Y/N): ");
            if (confirm.equalsIgnoreCase("Y")) {
                saveData();
            }
        }
        view.showMessage("Exiting program...");
        System.exit(0);
    }

    // ====== TABLE DISPLAY ======
    private void showTableClubs(List<Club> clubs) {
        if (clubs.isEmpty()) {
            view.showMessage("No clubs found.");
            return;
        }
        System.out.printf("%-10s %-30s %-20s %-10s%n", "ClubID", "ClubName", "Sponsor", "Budget");
        System.out.println("---------------------------------------------------------------");
        for (Club c : clubs) {
            System.out.printf("%-10s %-30s %-20s %-10.2f%n",
                    c.getClubId(), c.getClubName(), c.getSponsorBrand(), c.getBudget());
        }
    }

    private void showTablePlayers(List<Player> players) {
        if (players.isEmpty()) {
            view.showMessage("No players found.");
            return;
        }
        System.out.printf("%-10s %-10s %-20s %-15s %-10s%n",
                "PlayerID", "ClubID", "Name", "Position", "Shirt#");
        System.out.println("---------------------------------------------------------------------");
        for (Player p : players) {
            System.out.printf("%-10s %-10s %-20s %-15s %-10d%n",
                    p.getPlayerID(), p.getClubID(), p.getPlayerName(),
                    p.getPosition(), p.getShirtNumber());
        }
    }
}