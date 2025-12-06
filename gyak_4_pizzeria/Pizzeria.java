import java.io.*;
import java.util.*;

public class Pizzeria {

    private Scanner scanner = new Scanner(System.in);

    public Pizza makePizza(String fileName) throws IOException {
        System.out.println("\n--- Pizza készítése innen: " + fileName + " ---");

        // 1. Recept szövegének beolvasása
        String recipeContent = readFileContents(fileName);

        // 2. Tészta adatainak kinyerése és objektum létrehozása
        PizzaDough dough = extractDough(recipeContent);
        
        // 3. Tészta elkészítésének szimulációja (Metódusok hívása)
        System.out.println("\n[Munkálatok a tésztával]");
        dough.mix();
        dough.knead();

        // Kelesztés idő bekérése
        System.out.print("Hány percig szeretnéd keleszteni a tésztát? (egész szám): ");
        int fermentTime = getIntInput();
        dough.ferment(fermentTime);

        // 4. Pizza összeállítása (Feltétek rárakása)
        List<String> toppingsList = extractToppings(recipeContent);
        Pizza pizza = new Pizza(dough, toppingsList);
        
        System.out.println("\n[Pizza összeállítása]");
        System.out.println("Feltétek felhelyezése: " + toppingsList);

        // 5. Sütés
        System.out.print("Hány percig szeretnéd sütni a pizzát? (egész szám): ");
        int bakeTime = getIntInput();
        pizza.bake(bakeTime);

        return pizza;
    }

    // Segédmetódus a fájl beolvasására
    private String readFileContents(String fileName) throws IOException {
        StringBuilder result = new StringBuilder();
        try (BufferedReader inFile = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = inFile.readLine()) != null) {
                result.append(line).append("\n");
            }
        }
        return result.toString();
    }

    // Tészta adatok parsere
    private PizzaDough extractDough(String recipe) {
        double flour = 0, water = 0, salt = 0, yeast = 0;
        String[] lines = recipe.split("\n");

        for (String line : lines) {
            String[] tokens = line.split(":");
            if (tokens.length == 2) {
                String key = tokens[0].trim().toLowerCase();
                String valueStr = tokens[1].trim();
                
                try {
                    // Csak akkor próbáljuk számmá alakítani, ha nem a toppings sor
                    if (!key.equals("toppings")) {
                        double amount = Double.parseDouble(valueStr);
                        switch (key) {
                            case "flour": flour = amount; break;
                            case "water": water = amount; break;
                            case "salt":  salt = amount; break;
                            case "yeast": yeast = amount; break;
                        }
                    }
                } catch (NumberFormatException e) {
                    // Nem szám, figyelmen kívül hagyjuk
                }
            }
        }
        return new PizzaDough(flour, water, salt, yeast);
    }

    // Feltét parser
    private List<String> extractToppings(String recipe) {
        List<String> toppings = new ArrayList<>();
        String[] lines = recipe.split("\n");

        for (String line : lines) {
            String[] tokens = line.split(":");
            if (tokens.length == 2) {
                if (tokens[0].trim().toLowerCase().equals("toppings")) {
                    String[] items = tokens[1].split(",");
                    for (String item : items) {
                        // Max 10 feltét ellenőrzése
                        if (toppings.size() < 10) {
                            toppings.add(item.trim());
                        }
                    }
                }
            }
        }
        return toppings;
    }
    
    // Segédmetódus a biztonságos szám bekéréshez
    private int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Érvénytelen! Kérlek egész számot adj meg: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // buffer ürítése
        return value;
    }
}