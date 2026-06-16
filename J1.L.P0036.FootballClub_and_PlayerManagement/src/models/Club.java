/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
 /*
 * package models;
 */
package models;

import tools.Acceptable;

public class Club {

    private String clubID;
    private String clubName;
    private String sponsorBrand;
    private double budget;

    public Club() {
    }

    public Club(String clubID, String clubName, String sponsorBrand, double budget) throws Exception {
        setClubID(clubID);
        setClubName(clubName);
        setSponsorBrand(sponsorBrand);
        setBudget(budget);
    }

    public String getClubID() {
        return clubID;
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

    public void setClubID(String clubID) throws Exception {
        if (Acceptable.isValid(clubID, Acceptable.CLUB_ID)) {
            this.clubID = clubID;
        } else {
            throw new Exception("Club ID must be in format CL-xxxx");
        }
    }

    public void setClubName(String clubName) throws Exception {
        if (Acceptable.isValid(clubName, Acceptable.NOT_EMPTY)) {
            this.clubName = clubName;
        } else {
            throw new Exception("Club Name cannot be empty");
        }
    }

    public void setSponsorBrand(String sponsorBrand) throws Exception {
        if (Acceptable.isValid(sponsorBrand, Acceptable.NOT_EMPTY)) {
            this.sponsorBrand = sponsorBrand;
        } else {
            throw new Exception("Sponsor Brand cannot be empty");
        }
    }

    public void setBudget(double budget) throws Exception {
        if (budget > 0) {
            this.budget = budget;
        } else {
            throw new Exception("Budget must be a positive real number");
        }
    }

    @Override
    public String toString() {
        return clubID + ", " + clubName + ", " + sponsorBrand + ", " + budget;
    }
}
