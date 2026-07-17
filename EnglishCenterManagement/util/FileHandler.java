package util;

import java.io.*;
import java.util.ArrayList;

public class FileHandler {
    public static void ghiFile(String tenFile, ArrayList<String> data) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile));
        for(String s : data) {
            bw.write(s);
            bw.newLine();
        }
        bw.close();
    }

    public static ArrayList<String> docFile(String tenFile) throws IOException {
        ArrayList<String> data = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(tenFile));
        String line;
        while((line = br.readLine()) != null) {
            data.add(line);
        }
        br.close();
        return data;
    }
}
