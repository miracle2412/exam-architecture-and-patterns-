/**
 * File - листовий елемент Composite.
 * Файл не містить інших елементів, тому просто повертає власний розмір.
 */
public class File implements FileSystemItem {
    private final String name;
    private final long sizeBytes;

    public File(String name, long sizeBytes) {
        this.name = name;
        this.sizeBytes = sizeBytes;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getSize() {
        return sizeBytes;
    }

    @Override
    public void display(int indent) {
        System.out.println(Indent.spaces(indent) + "- " + name + " (" + sizeBytes + "B)");
    }
}
