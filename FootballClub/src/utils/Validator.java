package utils;

import java.util.regex.Pattern;
import entities.Position;

public class Validator {

    // Regex pattern for Club ID: CL-xxxx
    public static final String CLUB_ID_PATTERN = "^CL-\\d{4}$";
    // Regex pattern for Player ID: Pxxxx
    public static final String PLAYER_ID_PATTERN = "^P\\d{4}$";

    //isValid 
    public static boolean isValidClubID(String clubID) {
        return clubID != null && clubID.matches(CLUB_ID_PATTERN);
    }

    public static boolean isValidPlayerID(String playerID) {
        return playerID != null && playerID.matches(PLAYER_ID_PATTERN);   
    }

    public static boolean isValidClubName(String clubName) {
        return clubName != null && !clubName.trim().isEmpty();
    }

    public static boolean isValidSponsorBrand(String sponsorBrand) {
        return sponsorBrand != null && !sponsorBrand.trim().isEmpty();
    }

    public static boolean isValidBudget(double budget) {
        return budget > 0;
    }

    public static boolean isValidPlayerName(String playerName) {
        return playerName != null && !playerName.trim().isEmpty();
    }

    public static boolean isValidPosition(String positionStr) {
        try {
            Position.fromString(positionStr);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public static boolean isValidShirtNumber(int shirtNumber) {
        return shirtNumber >= 1 && shirtNumber <= 99;
    }
}
