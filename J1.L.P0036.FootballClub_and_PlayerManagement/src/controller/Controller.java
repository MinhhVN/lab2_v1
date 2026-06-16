/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import bo.ClubManager;
import bo.PlayerManager;
import models.Club;
import models.Player;
import tools.Acceptable;
import tools.Inputter;
import view.Menu;

public class Controller {

    private Menu menu;
    private ClubManager clubs;
    private PlayerManager players;
    private Inputter input;

    public Controller() {
        menu = new Menu();
        clubs = new ClubManager();
        players = new PlayerManager(clubs);
        input = new Inputter();
    }

    public void start() {
        menu.add("List of all clubs");
        menu.add("Add a new club");
        menu.add("Search for a club by ID");
        menu.add("Update a club by ID");
        menu.add("List of all clubs with budget <= input value");
        menu.add("List all players (Sorted by Club Name & Shirt Number)");
        menu.add("Search players by partial player name");
        menu.add("Add a new player");
        menu.add("Remove a player with ID");
        menu.add("Update a player with an ID");
        menu.add("List all players by a specific position");
        menu.add("Save data to files");
        menu.add("Load data from files");
        menu.add("Quit program");

        try {
            clubs.readFromFile();
            players.readFromFile();
        } catch (Exception e) {
            System.out.println("Load data failed on startup!");
        }

        while (true) {
            menu.showMenu();
            int choice = menu.getChoice();
            switch (choice) {
                case 1:
                    System.out.println(clubs.getTable(clubs.getAll()));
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
                    filterClubByBudget();
                    break;
                case 6:
                    listSortedPlayers();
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
                    searchPlayerByPosition();
                    break;
                case 12:
                    saveData();
                    break;
                case 13:
                    loadData();
                    break;
                case 14:
                    quitProgram();
                    break;
            }
        }
    }

    private void addClub() {
        try {
            String id = input.getString("Enter Club ID (CL-xxxx): ", "Invalid Format!", Acceptable.CLUB_ID);
            String name = input.getString("Enter Club Name: ", "Cannot be empty!", Acceptable.NOT_EMPTY);
            String sponsor = input.getString("Enter Sponsor Brand: ", "Cannot be empty!", Acceptable.NOT_EMPTY);
            double budget = input.getDouble("Enter Budget (Mil EUR): ", "Must be positive!", "Invalid Number", 0.1, Double.MAX_VALUE);

            if (clubs.add(new Club(id, name, sponsor, budget))) {
                System.out.println("Add club successfully!");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void searchClub() {
        String id = input.getString("Enter Club ID: ", "Invalid Format", Acceptable.CLUB_ID);
        Club c = clubs.searchById(id);
        if (c == null) {
            System.out.println("This club does not exist!");
        } else {
            System.out.println(c.toString());
        }
    }

    private void updateClub() {
        try {
            String id = input.getString("Enter Club ID to update: ", "Invalid Format", Acceptable.CLUB_ID);
            Club c = clubs.searchById(id);
            if (c == null) {
                System.out.println("This club does not exist!");
                return;
            }
            System.out.println("--- Leave blank if you don't want to change ---");
            String newName = input.getStringUpdate("New Name [" + c.getClubName() + "]: ",
                    "Cannot be empty", Acceptable.NOT_EMPTY, c.getClubName());
            String newSponsor = input.getStringUpdate("New Sponsor [" + c.getSponsorBrand() + "]: ",
                    "Cannot be empty", Acceptable.NOT_EMPTY, c.getSponsorBrand());
            double newBudget = input.getDoubleUpdate("New Budget [" + c.getBudget() + "]: ",
                    "Must be positive", "Invalid", 0.1, Double.MAX_VALUE, c.getBudget());

            c.setClubName(newName);
            c.setSponsorBrand(newSponsor);
            c.setBudget(newBudget);
            clubs.setSaved(false);
            System.out.println("Update club successfully!");
        } catch (Exception e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }

    private void filterClubByBudget() {
        double max = input.getDouble("Enter max budget: ", "Must be positive", "Invalid", 0.1, Double.MAX_VALUE);
        System.out.println(clubs.getTable(clubs.filterByBudget(max)));
    }

    private void listSortedPlayers() {
        players.sortByClubNameAndShirt();
        System.out.println(players.getTable(players.getAll()));
    }

    private void searchPlayerByName() {
        String name = input.getString("Enter partial name: ", "Cannot be empty", Acceptable.NOT_EMPTY);
        System.out.println(players.getTable(players.searchByName(name)));
    }

    private void addPlayer() {
        try {
            String id = input.getString("Enter Player ID (Pxxxx): ", "Invalid Format", Acceptable.PLAYER_ID);
            System.out.println(clubs.getTable(clubs.getAll()));
            String cId = input.getString("Enter existing Club ID (CL-xxxx): ", "Invalid Format", Acceptable.CLUB_ID);
            String name = input.getString("Enter Player Name: ", "Cannot be empty", Acceptable.NOT_EMPTY);
            String position = input.getString("Enter Position (Goalkeeper, Defender, Midfielder, Forward, Winger): ", "Invalid Position", Acceptable.POSITION);
            int shirt = input.getInt("Enter Shirt Number (1-99): ", "Must be 1-99", "Invalid Number", 1, 99);

            if (players.add(new Player(id, cId, name, position, shirt))) {
                System.out.println("Add player successfully!");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void removePlayer() {
        try {
            String id = input.getString("Enter Player ID to remove: ", "Invalid Format", Acceptable.PLAYER_ID);
            if (players.remove(id)) {
                System.out.println("Remove successfully!");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void updatePlayer() {
        try {
            String id = input.getString("Enter Player ID to update: ", "Invalid Format", Acceptable.PLAYER_ID);
            Player p = players.searchById(id);
            if (p == null) {
                System.out.println("This player does not exist!");
                return;
            }
            System.out.println("--- Leave blank if you don't want to change ---");
            String newName = input.getStringUpdate("New Name [" + p.getPlayerName() + "]: ", "Cannot be empty", Acceptable.NOT_EMPTY, p.getPlayerName());
            String newPos = input.getStringUpdate("New Position [" + p.getPosition() + "]: ", "Invalid Position", Acceptable.POSITION, p.getPosition());
            int newShirt = input.getIntUpdate("New Shirt [" + p.getShirtNumber() + "]: ", "Must be 1-99", "Invalid", 1, 99, p.getShirtNumber());

            if (newShirt != p.getShirtNumber() && players.isShirtNumberDuplicate(p.getClubID(), newShirt, p.getPlayerID())) {
                System.out.println("This shirt number already exists in this club!");
                return;
            }

            p.setPlayerName(newName);
            p.setPosition(newPos);
            p.setShirtNumber(newShirt);
            players.setSaved(false);
            System.out.println("Update player successfully!");
        } catch (Exception e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }

    private void searchPlayerByPosition() {
        String pos = input.getString("Enter Position to search: ", "Invalid Position", Acceptable.POSITION);
        System.out.println(players.getTable(players.searchByPosition(pos)));
    }

    private void saveData() {
        try {
            clubs.saveToFile();
            players.saveToFile();
            System.out.println("Save data successfully!");
        } catch (Exception e) {
            System.out.println("Save failed!");
        }
    }

    private void loadData() {
        try {
            clubs.readFromFile();
            players.readFromFile();
            System.out.println("Load data successfully!");
        } catch (Exception e) {
            System.out.println("Load data failed!");
        }
    }

    private void quitProgram() {
        if (!clubs.isSaved() || !players.isSaved()) {
            if (menu.confirmYesNo("You have unsaved changes. Do you want to save before quitting? (Y/N): ")) {
                saveData();
            }
        }
        System.out.println("Goodbye!");
        System.exit(0);
    }
}
