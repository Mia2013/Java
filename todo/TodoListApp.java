
import java.util.*;
import java.io.*;

// Mentsd el TodoListApp.java néven!
public class TodoListApp {

    static List<Todo> todos = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println(">>> PROGRAM INDITASA...");

        // 1. DUMMY ADATOK FELVÉTELE (Létrehozás)
        System.out.println("\n[1] 5 db dummy adat felvetele a listaba...");
        todos.add(new Todo("Java hazifeladat", "Iskola", 2, "HIGH", "OPEN"));
        todos.add(new Todo("Bevasarlas a Tescoban", "Otthon", 1, "NORMAL", "OPEN"));
        todos.add(new Todo("Kutyasetaltatas", "Hobbi", 1, "LOW", "COMPLETE"));
        todos.add(new Todo("Fogaszat idopont", "Egeszseg", 5, "HIGH", "OPEN"));
        todos.add(new Todo("Szulinapi ajandek", "Csalad", 10, "NORMAL", "OPEN"));

        // 2. LISTÁZÁS (Minden)
        System.out.println("\n[2] Teljes lista kiiratasa:");
        listAll();

        // 3. MÓDOSÍTÁS (Update)
        System.out.println("\n[3] Elso feladat (Java hazi) modositasa KESZ-re...");
        if (!todos.isEmpty()) {
            Todo t = todos.get(0);
            t.status = "COMPLETE";
            t.priority = "LOW"; // Ha már kész, nem sürgős
            System.out.println(" -> Modositva: " + t);
        }

        // 4. SZŰRÉS (Csak a HIGH prioritásúak)
        System.out.println("\n[4] Csak a 'HIGH' prioritasu feladatok listazasa:");
        for (Todo t : todos) {
            if (t.priority.equals("HIGH")) {
                System.out.println(" ! FONTOS: " + t.title + " (" + t.day + ". nap)");
            }
        }

        // 5. TÖRLÉS (Delete)
        System.out.println("\n[5] A 'Bevasarlas' torlese a listabol...");
        // Megkeressük és töröljük
        Todo toDelete = null;
        for (Todo t : todos) {
            if (t.title.contains("Bevasarlas")) {
                toDelete = t;
                break;
            }
        }
        if (toDelete != null) {
            todos.remove(toDelete);
            System.out.println(" -> Torolve: " + toDelete.title);
        }

        // 6. ÚJRA LISTÁZÁS (Ellenőrzés)
        System.out.println("\n[6] Maradek lista ellenorzese:");
        listAll();

        // 7. MENTÉS FÁJLBA
        System.out.println("\n[7] Adatok mentese a 'teendok.txt' fajlba...");
        saveToFile("teendok.txt");

        // 8. VISSZAOLVASÁS TESZTJE
        System.out.println("\n[8] Visszaolvasas tesztelese (lista torlese es ujratoltese)...");
        todos.clear(); // Kitöröljük a memóriából
        loadFromFile("teendok.txt"); // Visszatöltjük fájlból
        listAll(); // Kiírjuk, hogy sikerült-e

        System.out.println("\n>>> PROGRAM VEGE.");
    }

    // --- SEGÉDMETÓDUSOK ---
    static void listAll() {
        if (todos.isEmpty()) {
            System.out.println("(Ures lista)");
        }
        for (int i = 0; i < todos.size(); i++) {
            System.out.println((i + 1) + ". " + todos.get(i).toString());
        }
    }

    static void saveToFile(String filename) {
        try {
            FileWriter fw = new FileWriter(filename);
            for (Todo t : todos) {
                // Formátum: Cim;Kategoria;Nap;Prioritas;Statusz
                fw.write(t.title + ";" + t.category + ";" + t.day + ";" + t.priority + ";" + t.status + "\n");
            }
            fw.close();
            System.out.println(" -> SIKERES MENTES.");
        } catch (IOException e) {
            System.out.println(" -> HIBA MENTESKOR.");
        }
    }

    static void loadFromFile(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            return;
        }

        try {
            Scanner fSc = new Scanner(file);
            while (fSc.hasNextLine()) {
                String line = fSc.nextLine();
                String[] p = line.split(";"); // Pontosvesszőnél vágunk
                if (p.length == 5) {
                    todos.add(new Todo(p[0], p[1], Integer.parseInt(p[2]), p[3], p[4]));
                }
            }
            fSc.close();
            System.out.println(" -> SIKERES BETOLTES.");
        } catch (Exception e) {
            System.out.println(" -> HIBA BETOLTESKOR.");
        }
    }
}

// --- ADAT OSZTÁLY ---
class Todo {

    String title;
    String category;
    int day;         // 1-30
    String priority; // HIGH, NORMAL, LOW
    String status;   // OPEN, COMPLETE

    public Todo(String title, String category, int day, String priority, String status) {
        this.title = title;
        this.category = category;
        this.day = day;
        this.priority = priority;
        this.status = status;
    }

    @Override
    public String toString() {
        return "[" + status + "] " + title + " (Kat: " + category + ", Nap: " + day + ", Prio: " + priority + ")";
    }
}
