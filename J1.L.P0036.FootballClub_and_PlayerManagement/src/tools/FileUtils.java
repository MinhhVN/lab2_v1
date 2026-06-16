/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/*
 * package tools;
 */
package tools;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;

public class FileUtils {
    private String fileName;

    public FileUtils(String fileName) {
        this.fileName = fileName;
    }

    public List<String> readDataFromFile() throws IOException {
        File file = new File(fileName);
        if (!file.exists()) return null;
        return Files.readAllLines(file.toPath(), StandardCharsets.UTF_8);
    }

    public void saveDataToFile(List<String> lines) throws IOException {
        Files.write(new File(fileName).toPath(), lines, StandardCharsets.UTF_8);
    }
}