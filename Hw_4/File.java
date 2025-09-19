public class File extends FileSystemElement {
    /**
     * Constructor for the File class. Initializes the name of the file and the parent directory.
     * @param name The name of the file.
     * @param parent The parent directory of the file.
     */
    public File(String name, FileSystemElement parent) {
        super(name, parent);
    }

    /**
     * Prints the file with the given prefix.
     * @param prefix The prefix to print before the file name.
     */
    public void print(String prefix) {
        System.out.println(prefix + getName());
    }

    /**
     * Prints the file with the given prefix and the date created.
     * @param prefix The prefix to print before the file name.
     */
    public void printWithTime(String prefix) {
        System.out.println(prefix + getName() + "  " + getDateCreated());
    }
}
