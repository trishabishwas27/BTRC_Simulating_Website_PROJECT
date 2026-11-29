package org.main.btrc_simulating_website_project;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;


public final class BinFileHandler {

    private BinFileHandler() {
    }


    public static void save(String fileName, Object obj) {
        File f = new File(fileName);
        try (FileOutputStream fos = new FileOutputStream(f, true);
             ObjectOutputStream oos = f.length() > 0
                     ? new AppendableObjectOutputStream(fos)
                     : new ObjectOutputStream(fos)) {
            oos.writeObject(obj);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static <T> ArrayList<T> loadAll(String fileName) {
        ArrayList<T> list = new ArrayList<>();
        File f = new File(fileName);
        if (!f.exists() || f.length() == 0) {
            return list;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                list.add((T) ois.readObject());
            }
        } catch (java.io.EOFException e) {
            // end of the file: normal way to stop
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


    public static void rewriteAll(String fileName, List<?> list) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            for (Object obj : list) {
                oos.writeObject(obj);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static <T> void updateWhere(String fileName, Predicate<T> matches, Consumer<T> change) {
        ArrayList<T> list = loadAll(fileName);
        for (T item : list) {
            if (matches.test(item)) {
                change.accept(item);
            }
        }
        rewriteAll(fileName, list);
    }


    public static <T> void upsert(String fileName, T obj, Predicate<T> isSameRecord) {
        ArrayList<T> list = loadAll(fileName);
        boolean replaced = false;
        for (int i = 0; i < list.size(); i++) {
            if (isSameRecord.test(list.get(i))) {
                list.set(i, obj);
                replaced = true;
            }
        }
        if (replaced) {
            rewriteAll(fileName, list);
        } else {
            save(fileName, obj);
        }
    }
}
