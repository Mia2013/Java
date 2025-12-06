import java.util.*;
import java.io.*;

public class PhotoApp {

    public static void main(String[] args) {
        // 1. KAMERA LÉTREHOZÁSA ÉS FELTÖLTÉSE (DUMMY ADATOK)
        System.out.println("--- 1. Fenykepezes folyamatban... ---");
        Camera camera = new Camera();
        
        for (int i = 1; i <= 5; i++) {
            camera.addPhoto("kep_" + i + ".jpg");
        }

        // 2. GALÉRIA LISTÁZÁSA
        camera.showPhotos();

        // 3. ALBUM LÉTREHOZÁSA
        System.out.println("\n--- 2. Album letrehozasa: 'Nyaralas' ---");
        PhotoAlbum album = new PhotoAlbum("Nyaralas");

        // 4. KÉPEK ÁTHELYEZÉSE (Jeles szint: kikerül a galériából, bekerül az albumba)
        System.out.println("kep_1.jpg es kep_2.jpg athelyezese az albumba...");
        
        // Mozgatás logika
        String move1 = "kep_1.jpg";
        camera.deletePhoto(move1); // Kivesszük
        album.addPhoto(move1);     // Betesszük

        String move2 = "kep_2.jpg";
        camera.deletePhoto(move2);
        album.addPhoto(move2);

        // 5. EREDMÉNY ELLENŐRZÉSE
        album.showPhotos();  // Album tartalma
        camera.showPhotos(); // Galéria tartalma (már hiányoznak belőle az áthelyezettek)

        // 6. MENTÉS FÁJLBA
        saveData(camera, album);
    }

    // Egyszerű fájlba mentés
    static void saveData(Camera c, PhotoAlbum a) {
        try {
            FileWriter fw = new FileWriter("photodata.txt");
            fw.write("Galeria kepek:\n");
            for(String s : c.getPhotos()) fw.write(s + "\n");
            
            fw.write("Album (" + a.getName() + ") kepek:\n");
            for(String s : a.getPhotos()) fw.write(s + "\n");
            
            fw.close();
            System.out.println("\n--- Adatok fajlba mentve (photodata.txt) ---");
        } catch (IOException e) {
            System.out.println("Hiba menteskor.");
        }
    }
}

// --- OSZTÁLYOK ---

class Camera {
    private List<String> gallery = new ArrayList<>();

    public void addPhoto(String photo) {
        gallery.add(photo);
    }

    public void deletePhoto(String photo) {
        gallery.remove(photo);
    }

    public List<String> getPhotos() {
        return gallery;
    }

    public void showPhotos() {
        System.out.println(">> Galeria tartalma:");
        if(gallery.isEmpty()) System.out.println("(Ures)");
        for (String p : gallery) System.out.println("- " + p);
    }
}

class PhotoAlbum {
    private String name;
    private List<String> photos = new ArrayList<>();

    public PhotoAlbum(String name) {
        this.name = name;
    }

    public void addPhoto(String photo) {
        photos.add(photo);
    }

    public String getName() {
        return name;
    }

    public List<String> getPhotos() {
        return photos;
    }

    public void showPhotos() {
        System.out.println(">> Album (" + name + ") tartalma:");
        if(photos.isEmpty()) System.out.println("(Ures)");
        for (String p : photos) System.out.println("* " + p);
    }
}