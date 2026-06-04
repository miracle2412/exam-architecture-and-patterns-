import java.util.ArrayList;
import java.util.List;

/**
 * Directory - складений елемент Composite.
 * Директорія може містити і файли, і інші директорії.
 */
public class Directory implements FileSystemItem {
    private final String name;
    private final List<FileSystemItem> items = new ArrayList<>();

    public Directory(String name) {
        this.name = name;
    }

    public void add(FileSystemItem item) {
        items.add(item);
    }

    public void remove(FileSystemItem item) {
        items.remove(item);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getSize() {
        long totalSize = 0;

        // Поліморфізм: не важливо, item - це файл чи папка.
        // Кожен елемент сам знає, як порахувати свій розмір.
        for (FileSystemItem item : items) {
            totalSize += item.getSize();
        }

        return totalSize;
    }

    @Override
    public void display(int indent) {
        System.out.println(Indent.spaces(indent) + "+ " + name + "/");

        for (FileSystemItem item : items) {
            item.display(indent + 1);
        }
    }
}
