import java.util.ArrayList;

public class FileSystem {
    private Directory root;

    /**
     * Constructor for the FileSystem class. Initializes the root directory and the
     */
    public FileSystem() {
        root = new Directory("root", null);
        createDirectory("home", root);
    }

    /**
     * Creates a new file with the given name and parent directory.
     * @param name The name of the file to create.
     * @param parent The parent directory of the file.
     */
    public void createFile(String name, Directory parent) {
        File newFile = new File(name, parent);
        parent.addElement(newFile);
    }

    /**
     * Creates a new directory with the given name and parent directory.
     * @param name The name of the directory to create.
     * @param parent The parent directory of the directory.
     */
    public void createDirectory(String name, Directory parent) {
        Directory newDirectory = new Directory(name, parent);
        parent.addElement(newDirectory);
    }

    /**
     * Deletes the file with the given name from the parent directory.
     * @param name The name of the file to delete.
     * @param parent The parent directory of the file.
     */
    public void deleteFile(String name, Directory parent) {
        if (!search(name, root)) return;
        for (FileSystemElement element : parent.getChildren()) {
            if (element.getName().equals(name)) {
                parent.removeElement(element);
                break;
            }
        }
    }

    /**
     * Deletes the directory with the given name from the parent directory.
     * @param name The name of the directory to delete.
     * @param parent The parent directory of the directory.
     */
    public void deleteDirectory(String name, Directory parent) {
        if (!search(name, root)) return;
        for (FileSystemElement element : parent.getChildren()) {
            System.out.println("Checking " + element.getName());
            if (element.getName().equals(name)) {
                for (FileSystemElement child : ((Directory) element).getChildren()) {
                    if (child instanceof Directory) {
                        if (((Directory) child).getChildren().size() > 0) {
                            System.out.println("Deleting " + child.getName());
                            deleteDirectory(child.getName(), (Directory) child.getParent());
                        }
                        else {
                            ((Directory)child.getParent()).removeElement(child);
                        }
                    }
                    else {
                        deleteFile(child.getName(), (Directory)child.getParent());
                    }
                }
                parent.removeElement(element);
            }
        }
    }

    public void moveElement(String name, Directory newParent) {
        
    }

    /**
     * Searches for a file or directory with the given name in the given parent directory.
     * @param name The name of the file or directory to search for.
     * @param parent The parent directory to search in.
     */
    public boolean search(String name, Directory parent) {
        for (FileSystemElement element : parent.getChildren()) {
            if (element.getName().equals(name)) {
                return true;
            }
            if (element instanceof Directory) {
                if (search(name, (Directory) element)) {
                    return true;
                }
            }
        }
        return false;
    }   

    /**
     * Prints the directory tree starting from the given directory.
     * @param dir The directory to start printing the tree from.
     */
    public void printDirectoryTree(Directory dir) {
        ArrayList<String> path = new ArrayList<String>();
        Directory tdir = dir;
        while (dir != null) {
            path.add(0, dir.getName());
            dir = (Directory) dir.getParent();
        }
        int i;
        for (i = 0; i < path.size(); i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("  ");
            }
            System.out.print("*");
            System.out.print(path.get(i) + "/");
            if (i == path.size() - 1) {
                System.out.print(" (Current Directory)");
            }
            System.out.println();
        }

        for (FileSystemElement element : tdir.getChildren()) {
            for (int j = 0; j < i; j++) {
                System.out.print("  ");
            }
            if (element instanceof Directory) {
                System.out.println("*" + element.getName() + "/");
            }
            else {
                System.out.println(element.getName());
            }
        }
    }

    /**
     * Lists the contents of the given directory.
     * @param dir The directory to list the contents of.
     */
    public void listContents(Directory dir) {
        System.out.println("Contents of " + getCurrentPath(dir) + ":");
        for (FileSystemElement element : dir.getChildren()) {
            if (element instanceof Directory) {
                System.out.println("*" + element.getName() + "/");
            }
            else {
                System.out.println(element.getName());
            }
        }
    }

    /**
     * Sorts the contents of the given directory by date created.
     * @param dir The directory to sort the contents of.
     */
    public void sortDirectoryByDate(Directory dir) {
        for (FileSystemElement element : dir.getChildren()) {
            if (element instanceof Directory) {
                sortDirectoryByDate((Directory) element);
            }
        }
        dir.getChildren().sort((a, b) -> a.getDateCreated().compareTo(b.getDateCreated()));
    }

    /**
     * Returns the current path of the given directory.
     * @param dir The directory to get the current path of.
     */
    public String getCurrentPath(Directory dir) {
        ArrayList<String> path = new ArrayList<String>();
        while (dir != null) {
            path.add(0, dir.getName());
            dir = (Directory) dir.getParent();
        }
        if (path.size() > 1) {
            return "/" + String.join("/", path.subList(1, path.size()));
        }
        else {
            return "/";
        }
    }

    /**
     * Returns the current path of the given file.
     * @param file The file to get the current path of.
     */
    public String getCurrentPath(File file) {
        return getCurrentPath((Directory) file.getParent()) + "/" + file.getName();
    }

    /**
     * Changes the current directory to the directory specified by the given path.
     * @param path The path of the directory to change to.
     * @param currentDirectory The current directory.
     */
    public Directory changeDirectory(String path, Directory currentDirectory) {
        for (String dir : path.split("/")) {
            if (dir.equals("..")) {
                if (currentDirectory.getParent() != null) {
                    return (Directory) currentDirectory.getParent();
                }
                else {
                    return currentDirectory;
                }
            }
            else {
                for (FileSystemElement element : currentDirectory.getChildren()) {
                    if (element.getName().equals(dir)) {
                        if (element instanceof Directory) {
                            return (Directory) element;
                        }
                        else {
                            return currentDirectory;
                        }
                    }
                }
            }
        }
        return currentDirectory;
    }

    /**
     * Returns the root directory of the file system.
     */
    public Directory getRoot() {
        return root;
    }
}
