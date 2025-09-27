package com.ei.patterns.structural;
import java.util.*;

interface FileSystem {
    void showDetails();
}

class File implements FileSystem {
    private String name;
    public File(String name) { this.name = name; }
    public void showDetails() { System.out.println("File: " + name); }
}

class Folder implements FileSystem {
    private String name;
    private List<FileSystem> items = new ArrayList<>();
    public Folder(String name) { this.name = name; }
    public void add(FileSystem fs) { items.add(fs); }
    public void showDetails() {
        System.out.println("Folder: " + name);
        for (FileSystem fs : items) fs.showDetails();
    }
}

public class CompositeDemo {
    public static void main(String[] args) {
        File f1 = new File("a.txt");
        File f2 = new File("b.txt");
        Folder folder = new Folder("MyDocs");
        folder.add(f1);
        folder.add(f2);
        folder.showDetails();
    }
}
