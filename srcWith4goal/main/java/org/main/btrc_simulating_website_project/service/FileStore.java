package org.main.btrc_simulating_website_project.service;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

/**
 * Generic file store for one model class (ArrayList&lt;E&gt; idea from class).
 * Objects are written with ObjectOutputStream.writeObject() and read back with
 * ObjectInputStream.readObject() until EOFException, so the stream header is written
 * exactly ONCE per file (every save rewrites the whole file in a single session).
 * No database is used.
 */
public class FileStore<T extends Serializable> {

    /** Extension of the data files (all application data lives in the "data" folder). */
    public static final String EXTENSION = ".txt";
    private static final Path DATA_DIR = Paths.get("data");

    private final Path file;

    public FileStore(String baseName) {
        this.file = DATA_DIR.resolve(baseName + EXTENSION);
    }

    public boolean exists() {
        return Files.exists(file);
    }

    @SuppressWarnings("unchecked")
    public ArrayList<T> readAll() {
        ArrayList<T> items = new ArrayList<>();
        if (!exists()) {
            return items;
        }
        try (FileInputStream fis = new FileInputStream(file.toFile());
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            while (true) {
                items.add((T) ois.readObject());
            }
        } catch (EOFException endOfFile) {
            // normal end of the loop: every object has been read
        } catch (IOException | ClassNotFoundException e) {
            throw new StorageException("Could not read " + file, e);
        }
        return items;
    }

    public void writeAll(List<T> items) {
        Path temp = Paths.get(file.toString() + ".tmp");
        try {
            Files.createDirectories(DATA_DIR);
            try (FileOutputStream fos = new FileOutputStream(temp.toFile());
                 ObjectOutputStream oos = new ObjectOutputStream(fos)) {
                for (T item : items) {
                    oos.writeObject(item);
                }
            }
            Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new StorageException("Could not write " + file, e);
        }
    }

    /** Adds one object to the file. */
    public void add(T item) {
        ArrayList<T> items = readAll();
        items.add(item);
        writeAll(items);
    }
}
