import java.util.Scanner;

public class Main {
    private static FileSystem fs = new FileSystem();
    private static Scanner scanner = new Scanner(System.in);
    private static Directory currentDirectory;

    public static void main(String[] args) {
        currentDirectory = fs.getRoot();
        int option;

        while (true) {
            System.out.println("Current directory: " + fs.getCurrentPath(currentDirectory));
            System.out.println("===== FILE SYSTEM MANAGEMENT MENU =====");
            System.out.println("1. Change Directory");
            System.out.println("2. List Directory Contents");
            System.out.println("3. Create File");
            System.out.println("4. Create Directory");
            System.out.println("5. Delete File");
            System.out.println("6. Delete Directory");
            System.out.println("7. Move File/Directory");
            System.out.println("8. Search File/Directory");
            System.out.println("9. Print Directory Tree");
            System.out.println("10. Sort Contents by Date");
            System.out.println("11. Exit");
            System.out.println("=======================================");
            System.out.print("Please select an option: ");

            option = scanner.nextInt();

            switch (option) {
                case 1:
                    System.out.println("Enter the path of the directory: ");
                    String path = scanner.next();
                    currentDirectory = fs.changeDirectory(path, currentDirectory);
                    break;
                case 2:
                    fs.listContents(currentDirectory);
                    break;
                case 3:
                    System.out.println("Enter the name of the file: ");
                    String fileName = scanner.next();
                    fs.createFile(fileName, currentDirectory);
                    break;
                case 4:
                    System.out.println("Enter the name of the directory: ");
                    String directoryName = scanner.next();
                    fs.createDirectory(directoryName, currentDirectory);
                    break;
                case 5:
                    System.out.println("Enter the name of the file: ");
                    String fileToDelete = scanner.next();
                    fs.deleteFile(fileToDelete, currentDirectory);
                    break;
                case 6:
                    System.out.println("Enter the name of the directory: ");
                    String directoryToDelete = scanner.next();
                    fs.deleteDirectory(directoryToDelete, currentDirectory);
                    break;
                case 7:
                    // fs.moveElement();
                    break;
                case 8:
                    System.out.println("Enter the name of the file/directory: ");
                    String elementToSearch = scanner.next();
                    if(fs.search(elementToSearch, fs.getRoot())) {
                        System.out.println("Element found.");
                    }
                    else {
                        System.out.println("Element not found.");
                    }
                    break;
                case 9:
                    fs.printDirectoryTree(currentDirectory);
                    break;
                case 10:
                    fs.sortDirectoryByDate(currentDirectory);
                    currentDirectory.printWithTime(" ");
                    break;
                case 11:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
