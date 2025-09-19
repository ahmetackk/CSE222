import java.sql.Timestamp;

public abstract class FileSystemElement {
    protected String name;
    protected Timestamp dateCreated;
    protected FileSystemElement parent;

    /**
     * Constructor for the FileSystemElement class. Initializes the name of the element and the parent directory.
     * @param name The name of the element.
     * @param parent The parent directory of the element.
     */
    public FileSystemElement(String name, FileSystemElement parent) {
        this.name = name;
        this.parent = parent;
        this.dateCreated = new Timestamp(System.currentTimeMillis());
    }

    /**
     * Returns the name of the element.
     * @return The name of the element.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the date the element was created.
     * @return The date the element was created.
     */
    public Timestamp getDateCreated() {
        return dateCreated;
    }

    /**
     * Returns the parent directory of the element.
     * @return The parent directory of the element.
     */
    public FileSystemElement getParent() {
        return parent;
    }

    /**
     * Sets the parent directory of the element.
     * @param parent The parent directory of the element.
     */
    public void setParent(FileSystemElement parent) {
        this.parent = parent;
    }

    /**
     * Prints the element with the given prefix.
     * @param prefix The prefix to print before the element name.
     */
    public abstract void print(String prefix);

    /**
     * Prints the element with the given prefix and the date created.
     * @param prefix The prefix to print before the element name.
     */
    public abstract void printWithTime(String prefix);
}
