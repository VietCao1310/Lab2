package entities;


public class Club {

    private String clubId;
    private String clubName;
    private String sponsorBrand;
    private double budget;

    //constructor
    public Club(String clubId, String clubName, String sponsorBrand, double budget) {
        this.clubId = clubId;
        this.clubName = clubName;
        this.sponsorBrand = sponsorBrand;
        this.budget = budget;
    }

    //getter 
    public String getClubId() {
        return clubId;
    }

    public String getClubName() {
        return clubName;
    }

    public String getSponsorBrand() {
        return sponsorBrand;
    }

    public double getBudget() {
        return budget;
    }
    
    //setter
    public void setClubId(String clubId) {
        this.clubId = clubId;
    }

    public void setClubName(String clubName) {
        this.clubName = clubName;
    }

    public void setSponsorBrand(String sponsorBrand) {
        this.sponsorBrand = sponsorBrand;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    @Override
    public String toString() {
        return clubId + "," + clubName + "," + sponsorBrand + "," + budget;
    }
    
    
    
    
}
