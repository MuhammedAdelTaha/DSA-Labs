import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static final String RED = "\033[0;31m";
    public static final String GREEN = "\033[0;32m";
    public static final String RESET = "\033[0m";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to out Dictionary");
        System.out.println("Enter 1 for AVL type\n" + "Enter 2 for Red-Black type");
        int type = scanner.nextInt();
        while (type != 1 && type != 2) {
            System.out.println("Enter 1 or 2");
            type = scanner.nextInt();
        }
        Dictionary dictionary = new Dictionary(type == 1 ? "AVL" : "RED-BLACK");
        while (true) {
            System.out.println("Operations Available...");
            System.out.println(
                    "Insertion -> 1\nDeletion -> 2\nSearch -> 3\nBatch Insert -> 4\nBatch Delete -> 5\nSize -> 6\nTree Height -> 7");
            int op = scanner.nextInt();
            while (op <= 0 || op > 7) {
                System.out.println("Please choose a valid operation");
                System.out.println(
                        "Insertion -> 1\nDeletion -> 2\nSearch -> 3\nBatch Insert -> 4\nBatch Delete -> 5\nSize -> 6\nTree Height -> 7");
                op = scanner.nextInt();
            }
            switch (op) {
                case 1:
                    System.out.println("Enter a Word");
                    scanner.nextLine();
                    String str = scanner.nextLine();
                    String[] strings = str.split(" ");
                    while (!check(strings)) {
                        str = scanner.nextLine();
                        strings = str.split(" ");
                    }
                    dictionary.insert(strings[0]);
                    break;
                case 2:
                    System.out.println("What is the word you want to delete ?");
                    scanner.nextLine();
                    str = scanner.nextLine();
                    strings = str.split(" ");
                    while (!check(strings)) {
                        str = scanner.nextLine();
                        strings = str.split(" ");
                    }
                    dictionary.delete(strings[0]);
                    break;
                case 3:
                    System.out.println("What is the word you want to search for ?");
                    scanner.nextLine();
                    str = scanner.nextLine();
                    strings = str.split(" ");
                    while (!check(strings)) {
                        str = scanner.nextLine();
                        strings = str.split(" ");
                    }
                    dictionary.search(strings[0]);
                    break;
                case 4:
                    System.out.println("Enter file path");
                    scanner.nextLine();
                    str = scanner.nextLine();
                    ArrayList<String> arrayList = dictionary.batchInsert(str);
                    if (arrayList.size() == 0) {
                        System.out.println(GREEN + "All words inserted successfully" + RESET);
                    } else {
                        System.out.println(RED + arrayList.size() + " Words failed to be inserted" + RESET);
                        try {
                            FileWriter fileWriter = new FileWriter(
                                    "D:\\CSE\\Java\\DS2WorkBench\\DSA-Labs\\Lab 1\\Ali Implementation\\log.txt");
                            PrintWriter printWriter = new PrintWriter(fileWriter);

                            for (String item : arrayList) {
                                printWriter.println(item);
                            }
                            printWriter.close();
                        } catch (IOException e) {
                            System.out.println("An error occurred while writing to file: " + e.getMessage());
                        }
                    }
                    break;
                case 5:
                    System.out.println("Enter file path");
                    scanner.nextLine();
                    str = scanner.nextLine();
                    arrayList = dictionary.batchDelete(str);
                    if (arrayList.size() == 0) {
                        System.out.println(GREEN + "All words deleted successfully" + RESET);
                    } else {
                        System.out.println(RED + arrayList.size() + " Words failed to be deleted" + RESET);
                        try {
                            FileWriter fileWriter = new FileWriter(
                                    "D:\\CSE\\Java\\DS2WorkBench\\DSA-Labs\\Lab 1\\Ali Implementation\\log.txt");
                            PrintWriter printWriter = new PrintWriter(fileWriter);
                            for (String item : arrayList) {
                                printWriter.println(item);
                            }
                            printWriter.close();
                        } catch (IOException e) {
                            System.out.println("An error occurred while writing to file: " + e.getMessage());
                        }
                    }
                    break;
                case 6:
                    dictionary.size();
                    break;
                case 7:
                    dictionary.height();
                    break;
            }
            System.out.print("\n");
        }
    }

    public static boolean check(String[] strings) {
        if (strings.length != 1) {
            System.out.println(RED + "One word only!" + RESET);
            return false;
        }
        return true;
    }
}
