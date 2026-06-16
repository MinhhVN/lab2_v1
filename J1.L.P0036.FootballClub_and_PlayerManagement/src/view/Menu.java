package view;

import java.util.ArrayList;
import tools.Inputter;

public class Menu extends ArrayList<String> {

    public Menu() {
        super();
    }

    public void showMenu() {
        System.out.println("================= EEL Management System =================");
        for (int i = 0; i < this.size(); i++) {
            System.out.println((i + 1) + ". " + this.get(i));
        }
        System.out.println("=========================================================");
    }

    public boolean confirmYesNo(String welcome) {
        Inputter input = new Inputter();
        String result = input.getString(welcome, "Just Y or N", "[YNyn]");
        return result.equalsIgnoreCase("Y");
    }

    public int getChoice() {
        Inputter input = new Inputter();
        return input.getInt("Enter your choice: ", "Out of range!", "Invalid number!", 1, this.size());
    }
}
