import java.util.LinkedList;
import java.util.List;

public class Directory extends FileSystemElement{
    private List<FileSystemElement> children;

    /**
     * Constructor for the Directory class. Initializes the name of the directory and the parent directory.
     * @param name The name of the directory.
     * @param parent The parent directory of the directory.
     */
    public Directory(String name, FileSystemElement parent) {
        super(name, parent);
        children = new LinkedList<>();
    }

    /**
     * Adds a new FileSystemElement to the directory.
     * @param element The FileSystemElement to add.
     */
    public void addElement(FileSystemElement element) {
        children.add(element);
    }

    /**
     * Removes a FileSystemElement from the directory.
     * @param element The FileSystemElement to remove.
     */
    public void removeElement(FileSystemElement element) {
        System.out.println("Removing " + element.getName());
        children.remove(element);
    }

    /**
     * Returns the list of children of the directory.
     * @return The list of children of the directory.
     */
    public List<FileSystemElement> getChildren() {
        return children;
    }

    /**
     * Returns the child with the given name.
     */
    public void print(String prefix) {
        System.out.println(prefix + "*" + getName() + "/");
        for (FileSystemElement element : children) {
            element.print(prefix + "  ");
        }
    }

    /**
     * Prints the directory tree with the date created.
     * @param prefix The prefix to print before the directory name.
     */
    public void printWithTime(String prefix) {
        System.out.println(prefix + "*" + getName() + "/" + "  " + getDateCreated());
        for (FileSystemElement element : children) {
            element.printWithTime(prefix + "  ");
        }
    }
}
