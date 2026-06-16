/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
 /*
 * package bo;
 */
package bo;

import models.Club;
import tools.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ClubManager implements Workable<Club> {

    private List<Club> list;
    private FileUtils fileManager;
    private boolean saved;

    public ClubManager() {
        list = new ArrayList<>();
        String pathFile = new File("src").getAbsolutePath() + "\\data\\clubs.txt";
        fileManager = new FileUtils(pathFile);
        saved = true;
    }

    @Override
    public List<Club> getAll() {
        return list;
    }

    @Override
    public boolean isSaved() {
        return saved;
    }

    @Override
    public void setSaved(boolean status) {
        this.saved = status;
    }

    @Override
    public void readFromFile() throws Exception {
        list.clear();
        List<String> lines = fileManager.readDataFromFile();
        if (lines != null) {
            for (String line : lines) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] arr = line.split(",");
                if (arr.length == 4) {
                    add(new Club(arr[0].trim(), arr[1].trim(), arr[2].trim(), Double.parseDouble(arr[3].trim())));
                }
            }
        }
        saved = true;
    }

    @Override
    public void saveToFile() throws Exception {
        List<String> lines = new ArrayList<>();
        for (Club c : list) {
            lines.add(c.toString());
        }
        fileManager.saveDataToFile(lines);
        saved = true;
    }

    @Override
    public Club searchById(String id) {
        for (Club c : list) {
            if (c.getClubID().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    @Override
    public boolean add(Club club) throws Exception {
        if (searchById(club.getClubID()) != null) {
            throw new Exception("This club ID already exists!");
        }
        list.add(club);
        saved = false;
        return true;
    }

    public List<Club> filterByBudget(double maxBudget) {
        List<Club> result = new ArrayList<>();
        for (Club c : list) {
            if (c.getBudget() <= maxBudget) {
                result.add(c);
            }
        }
        return result;
    }

    @Override
    public String getTable(List<Club> data) {
        if (data == null || data.isEmpty()) {
            return "No clubs found.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-10s | %-25s | %-15s | %-10s\n", "Club ID", "Club Name", "Sponsor", "Budget"));
        sb.append("-----------------------------------------------------------------------\n");
        for (Club c : data) {
            sb.append(String.format("%-10s | %-25s | %-15s | %.1f\n", c.getClubID(), c.getClubName(), c.getSponsorBrand(), c.getBudget()));
        }
        return sb.toString();
    }
}
