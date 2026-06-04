/**
 * Спільний інтерфейс для всіх елементів файлової системи.
 * Це основа патерну Composite: і файл, і папка мають однаковий тип.
 */
public interface FileSystemItem {
    String getName();

    long getSize();

    void display(int indent);
}
