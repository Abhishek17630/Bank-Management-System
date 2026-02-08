package com.ChoudharyBank.util;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class IdGenerator {
    private static final Path CUSTOMER_ID_FILE = Paths.get("data", "customer-seq.txt");
    private static final Path ACCOUNT_ID_FILE = Paths.get("data", "account-seq.txt");

    private static int readLastNumber(Path filePath){
        try{
            if(!Files.exists(filePath)) return 100;
            try (BufferedReader br = Files.newBufferedReader(filePath)){
                String line = br.readLine();
                if(line == null || line.trim().isEmpty()) return 100;
                return Integer.parseInt(line.trim());
            }
        }catch(Exception e){
            return 100;
        }
    }

    private static void saveLastNumber(Path filePath,int num){
        try{
            if(!Files.exists(filePath.getParent())){
                Files.createDirectories(filePath.getParent());
            }
            try (BufferedWriter bw = Files.newBufferedWriter(filePath)){
                bw.write(String.valueOf(num));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String customerId(){
        int last = readLastNumber(CUSTOMER_ID_FILE);
        int next = last+1;
        saveLastNumber(CUSTOMER_ID_FILE,next);
        return "C"+next;
    }

    public static String accountId(){
        int last = readLastNumber(ACCOUNT_ID_FILE);
        int next = last+1;
        saveLastNumber(ACCOUNT_ID_FILE,next);
        return "A"+next;
    }

}
