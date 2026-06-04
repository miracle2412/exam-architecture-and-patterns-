public class Main {
    public static void main(String[] args) {
        FileSystemExample example = createFileSystem();

        printTree(example.root);
        printSizes(example.root, example.src, example.docs);
        printExplanation();
    }

    private static FileSystemExample createFileSystem() {
        Directory root = new Directory("root");
        Directory docs = new Directory("docs");
        Directory src = new Directory("src");
        Directory subdir = new Directory("subdir");

        docs.add(new File("readme.txt", 1200));
        docs.add(new File("spec.pdf", 45000));

        subdir.add(new File("utils.java", 1800));
        src.add(new File("main.java", 3400));
        src.add(subdir);

        root.add(docs);
        root.add(src);
        root.add(new File("build.xml", 890));

        return new FileSystemExample(root, docs, src);
    }

    private static void printTree(Directory root) {
        System.out.println("=== Структура файлової системи ===");
        root.display(0);
    }

    private static void printSizes(Directory root, Directory src, Directory docs) {
        System.out.println();
        System.out.println("=== Розміри директорій ===");
        System.out.println("root: " + root.getSize() + "B");
        System.out.println("src:  " + src.getSize() + "B");
        System.out.println("docs: " + docs.getSize() + "B");
    }

    private static void printExplanation() {
        System.out.println();
        System.out.println("=== Пояснення ===");
        System.out.println("Directory.getSize() не потрібно знати, чи елемент є файлом або директорією.");
        System.out.println("Усі вузли реалізують FileSystemItem, тому для кожного можна викликати getSize().");
        System.out.println("Файл повертає власний розмір, а директорія рекурсивно підсумовує розміри своїх елементів.");
    }

    private static class FileSystemExample {
        private final Directory root;
        private final Directory docs;
        private final Directory src;

        private FileSystemExample(Directory root, Directory docs, Directory src) {
            this.root = root;
            this.docs = docs;
            this.src = src;
        }
    }
}
