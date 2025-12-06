import java.util.*;
import java.io.*;

public class PizzaApp {

    public static void main(String[] args) {
        new PizzaApp().start();
    }

    void start() {
        Pizzeria pizzeria = new Pizzeria();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Add meg a recept fájl nevét (margherita): ");
        String fileName = scanner.nextLine();

        try {
            // A pizzeria végzi a dolgát, és visszaadja a kész pizzát
            Pizza keszPizza = pizzeria.makePizza(fileName+".txt");
            
            System.out.println("\n---------------------------------");
            System.out.println("A PIZZA ELKÉSZÜLT ÉS TÁLALVA:");
            System.out.println(keszPizza);
            System.out.println("---------------------------------");

        } catch (IOException e) {
            System.err.println("Hiba történt a fájl olvasása közben: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Hiba történt a folyamat során: " + e.getMessage());
        }
    }
}