package com.example;

import com.example.SortingALgorithms.Sort_Array;

import java.io.*;
import java.util.Scanner;
import java.util.regex.Pattern;

public class App {
    public static final String RED = "\033[0;31m";
    public static final String RESET = "\033[0m";

    private static final Pattern pattern = Pattern.compile("-?\\d+(\\.\\d+)?");

    private static boolean isNumeric(String strNum) {
        if (strNum == null) {
            return false;
        }
        return pattern.matcher(strNum).matches();
    }

    private static void sort(Sort_Array sortArray, int sortType, int interMediate){
        switch (sortType) {
            case 1 -> sortArray.SimpleSort(interMediate);
            case 2 -> sortArray.EfficientSort(interMediate);
            case 3 -> sortArray.NonComparisonSort(interMediate);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Please, Enter the path of the array to be sorted...");

        String filePath;
        while(true){
            filePath = scanner.nextLine();
            File file = new File(filePath);
            if(file.exists())
                break;
            System.out.println(RED + "Please, enter a valid path..." + RESET);
        }
        Sort_Array sortArray = new Sort_Array(filePath);

        double type;
        while(true){
            System.out.println("""
                    Enter 1 for Simple Sort
                    Enter 2 for Efficient Sort
                    Enter 3 for Non Comparison Sort""");
            String typeStr = scanner.nextLine();
            if (isNumeric(typeStr)) {
                type = Double.parseDouble(typeStr);
                if(type == 1 || type == 2 || type == 3)
                    break;
            }
            System.out.println(RED + "Please, enter a valid choice..." + RESET);
        }

        while (true) {

            double op;
            while (true){
                System.out.println("Operations Available...");
                System.out.println("""
                        Intermediate Array -> 1
                        Sorted Array -> 2
                        Exit -> 3""");
                String opStr = scanner.nextLine();
                if (isNumeric(opStr)) {
                    op = Double.parseDouble(opStr);
                    if(op >= 1 && op <= 3)
                        break;
                }
                System.out.println(RED + "Please, enter a valid choice..." + RESET);
            }

            switch ((int) op) {
                case 1 -> {
                    System.out.print("Intermediate Array : \n");
                    sort(sortArray, (int) type, 1);
                }
                case 2 -> {
                    System.out.print("Sorted Array : \n");
                    sort(sortArray, (int) type, 0);
                }
                case 3 -> {
                    return;
                }
            }
            System.out.print("\n");
        }
    }
}
