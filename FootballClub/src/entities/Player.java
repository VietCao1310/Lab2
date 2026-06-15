package entities;

public class Player {
    private String playerID;
    private String clubID;       // reference to Club
    private String playerName;
    private Position position;   // use enum
    private int shirtNumber;
    
    //constructor
    public Player(String playerID, String clubID, String playerName, Position position, int shirtNumber) {
        this.playerID = playerID;
        this.clubID = clubID;   
        this.playerName = playerName;
        this.position = position;
        this.shirtNumber = shirtNumber;
    }

    // getter
    public String getPlayerID() {
        return playerID;
    }
    
    public String getClubID() {
        return clubID;
    }
    
    public String getPlayerName() {
        return playerName;
    }
    
    public Position getPosition() {
        return position;
    }
    
    public int getShirtNumber() {
        return shirtNumber;
    }
    
    //setter
    public void setClubID(String clubID) {
        this.clubID = clubID;
    }
    
    public void setPlayerID(String playerID) {
        this.playerID = playerID;
    }
    
    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }
   
    public void setPosition(Position position) {
        this.position = position;
    }



    public void setShirtNumber(int shirtNumber) {
        this.shirtNumber = shirtNumber;
    }

    @Override
    public String toString() {
        return playerID + ", " + clubID + ", " + playerName + ", " + position + ", " + shirtNumber;
    }
}
