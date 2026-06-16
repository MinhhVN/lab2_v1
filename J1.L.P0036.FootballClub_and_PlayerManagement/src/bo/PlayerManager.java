/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
 /*
 * package bo;
 */
package bo;

import models.Player;
import tools.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PlayerManager implements Workable<Player> {

    private List<Player> list;
    private FileUtils fileManager;
    private ClubManager clubManager;
    private boolean saved;

    public PlayerManager(ClubManager clubManager) {
        this.clubManager = clubManager;
        this.list = new ArrayList<>();
        String pathFile = new File("src").getAbsolutePath() + "\\data\\players.txt";
        fileManager = new FileUtils(pathFile);
        saved = true;
    }

    @Override
    public List<Player> getAll() {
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
                if (arr.length == 5) {
                    add(new Player(arr[0].trim(), arr[1].trim(), arr[2].trim(), arr[3].trim(), Integer.parseInt(arr[4].trim())));
                }
            }
        }
        saved = true;
    }

    @Override
    public void saveToFile() throws Exception {
        List<String> lines = new ArrayList<>();
        for (Player p : list) {
            lines.add(p.toString());
        }
        fileManager.saveDataToFile(lines);
        saved = true;
    }

    @Override
    public Player searchById(String id) {
        for (Player p : list) {
            if (p.getPlayerID().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    // Kiểm tra số áo bị trùng lặp trong nội bộ 1 CLB
    public boolean isShirtNumberDuplicate(String clubID, int shirtNumber, String currentPlayerID) {
        for (Player p : list) {
            if (p.getClubID().equalsIgnoreCase(clubID) && p.getShirtNumber() == shirtNumber) {
                if (currentPlayerID != null && p.getPlayerID().equalsIgnoreCase(currentPlayerID)) {
                    continue; // Bỏ qua chính nó khi update
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean add(Player player) throws Exception {
        if (searchById(player.getPlayerID()) != null) {
            throw new Exception("This player ID already exists!");
        }
        if (clubManager.searchById(player.getClubID()) == null) {
            throw new Exception("This club does not exist!");
        }
        if (isShirtNumberDuplicate(player.getClubID(), player.getShirtNumber(), null)) {
            throw new Exception("This shirt number already exists in this club!");
        }
        list.add(player);
        saved = false;
        return true;
    }

    public boolean remove(String id) throws Exception {
        Player p = searchById(id);
        if (p == null) {
            throw new Exception("This player does not exist!");
        }
        list.remove(p);
        saved = false;
        return true;
    }

    public List<Player> searchByName(String partialName) {
        List<Player> result = new ArrayList<>();
        for (Player p : list) {
            if (p.getPlayerName().toLowerCase().contains(partialName.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

    public List<Player> searchByPosition(String position) {
        List<Player> result = new ArrayList<>();
        for (Player p : list) {
            if (p.getPosition().equalsIgnoreCase(position)) {
                result.add(p);
            }
        }
        return result;
    }

    public void sortByClubNameAndShirt() {
        Collections.sort(list, new Comparator<Player>() {
            @Override
            public int compare(Player p1, Player p2) {
                String cName1 = clubManager.searchById(p1.getClubID()).getClubName();
                String cName2 = clubManager.searchById(p2.getClubID()).getClubName();
                int nameCompare = cName1.compareToIgnoreCase(cName2);
                if (nameCompare != 0) {
                    return nameCompare;
                }
                return Integer.compare(p1.getShirtNumber(), p2.getShirtNumber());
            }
        });
    }

    @Override
    public String getTable(List<Player> data) {
        if (data == null || data.isEmpty()) {
            return "No players found.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-10s | %-10s | %-25s | %-15s | %-5s\n", "Player ID", "Club ID", "Player Name", "Position", "Shirt"));
        sb.append("----------------------------------------------------------------------------\n");
        for (Player p : data) {
            sb.append(String.format("%-10s | %-10s | %-25s | %-15s | %-5d\n", p.getPlayerID(), p.getClubID(), p.getPlayerName(), p.getPosition(), p.getShirtNumber()));
        }
        return sb.toString();
    }
}
