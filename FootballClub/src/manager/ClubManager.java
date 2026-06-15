package manager;

import java.util.ArrayList;
import java.util.List;
import entities.Club;
import utils.Validator;

public class ClubManager {
    private List<Club> clubs;

    public ClubManager(List<Club> clubs) {
        this.clubs = clubs != null ? clubs : new ArrayList<>();
    }

    public List<Club> list() {
        return clubs;
    }

    public Club search(String id) {
        for (Club c : clubs) {
            if (c.getClubId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    public boolean add(Club club) {
        if (!Validator.isValidClubID(club.getClubId())) return false;
        if (search(club.getClubId()) != null) return false;
        clubs.add(club);
        return true;
    }

    public boolean update(String id, Club newClub) {
        Club existing = search(id);
        if (existing == null) return false;
        existing.setClubName(newClub.getClubName());
        existing.setSponsorBrand(newClub.getSponsorBrand());
        existing.setBudget(newClub.getBudget());
        return true;
    }

    public List<Club> filterByBudget(double maxBudget) {
        List<Club> result = new ArrayList<>();
        for (Club c : clubs) {
            if (c.getBudget() <= maxBudget) {
                result.add(c);
            }
        }
        return result;
    }
}
