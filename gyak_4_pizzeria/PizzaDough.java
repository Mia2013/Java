public class PizzaDough {

    private double flour;
    private double water;
    private double salt;
    private double yeast;

    public PizzaDough(double flour, double water, double salt, double yeast) {
        this.flour = flour;
        this.water = water;
        this.salt = salt;
        this.yeast = yeast;
    }

    public void mix() {
        System.out.println(" -> Hozzávalók összekeverése (Liszt: " + flour + "g, Víz: " + water + "ml, Só: " + salt + "g, Élesztő: " + yeast + "g)...");
    }

    public void knead() {
        System.out.println(" -> A tészta dagasztása folyamatban...");
    }

    public void ferment(int minutes) {
        System.out.println(" -> A tészta kelesztése " + minutes + " percig...");
    }

    @Override
    public String toString() {
        return String.format("Tészta [Liszt=%.1f, Víz=%.1f, Só=%.1f, Élesztő=%.1f]", flour, water, salt, yeast);
    }
}