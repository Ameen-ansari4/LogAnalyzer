package main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import entries.*;


public class Loglizer{

    public static List<Entry> logs = new ArrayList<>();
    public static Map<String, Integer> errors = new HashMap<>();
    public static Map.Entry<String, Integer> commonError;
    public static int infoCount;
    public static int warnCount;
    public static int errorCount;
    public static Entry first;
    public static Entry last;
    public static Scanner sc = new Scanner(System.in);
    public static String keyword;

    public static void main(String args[]){
        if(args.length <= 0){
            System.out.println("Expected log filename to work on:");
            return;
        }
        // add data from file to list
        addLogData(args[0]);

        analyzeLog();

        printSummary();

        searchByKeyword();

    }



    public static void addLogData(String filename){
        try(BufferedReader reader = new BufferedReader(new FileReader(filename))){
            String entry = null;

            while((entry = reader.readLine()) != null){
                logs.add(new Entry(entry));
            }
        }catch(Exception e){
            System.out.println(e);
        }
    }

    public static void analyzeLog(){
        for(Entry ent: logs){
            switch(ent.loglevel){
                case INFO:
                    infoCount++;
                    break;
                case WARN:
                    warnCount++;
                    break;
                case ERROR:
                    errorCount++;
                    errors.put(ent.message, errors.getOrDefault(ent.message, 0)+1);
                    break;
            }

        }
        commonError = errors.entrySet().iterator().next();

        for(Map.Entry<String, Integer> entry: errors.entrySet()){
           if(commonError.getValue() < entry.getValue()){
            commonError = entry;
           }
        }

        first = logs.get(0);
        last = logs.get(0);
        for(Entry ent: logs){
            if(first.timestamp.isAfter(ent.timestamp)){
                first = ent;
            }
            if(last.timestamp.isBefore(ent.timestamp)){
                last = ent;
            }
        }
    }

    public static void printSummary(){
       // System.out.print("\033[H\033[2J");
        System.out.println("============ LOG SUMMARY ===============\n");
        System.out.println("Total logs : "+ logs.size()+"\n");

        System.out.printf("%-10s : %4d\n", "INFO", infoCount);
        System.out.printf("%-10s : %4d\n", "WARN", warnCount);
        System.out.printf("%-10s : %4d\n\n", "ERROR", errorCount);

        System.out.println("Most common error:");
        System.out.println(commonError.getKey());
        System.out.println("Occurrences: "+commonError.getValue()+"\n");

        System.out.println("First Log:");
        System.out.println(first.timestamp.toLocalDate()+" "+first.timestamp.toLocalTime()+"\n");
        System.out.println("Last Log:");
        System.out.println(last.timestamp.toLocalDate()+" "+last.timestamp.toLocalTime()+"\n");

    }

    public static void searchByKeyword(){
        System.out.println("You can search log messages by keywords.");
        System.out.print("Search : ");
        keyword = sc.nextLine();

        if(keyword.trim().equals("")) return;
        for(Entry ent: logs){
            if(ent.message.toLowerCase().contains(keyword.toLowerCase())){
                System.out.println(ent);
            }
        }
    }

}