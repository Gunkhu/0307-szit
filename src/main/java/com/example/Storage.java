package com.example;

import java.io.FileWriter;
import java.io.IOException;

public class Storage {
    public static void WriteFile(String line){
        try {
            tryWriteFile(line);
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
    private static void tryWriteFile(String line) throws IOException {
        FileWriter fw = new FileWriter("adat.txt",true);
        fw.write(line);
        fw.close();
    }
}
