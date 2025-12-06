import java.util.List;

public class Pizza {

    private PizzaDough dough;
    private List<String> toppings;

    public Pizza(PizzaDough dough, List<String> toppings) {
        this.dough = dough;
        this.toppings = toppings;
    }

    public void bake(int minutes) {
        System.out.println(" -> SÜTÉS: A pizza sül a kemencében " + minutes + " percig.");
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(dough.toString());
        sb.append("\nFeltétek: ");
        if (toppings.isEmpty()) {
            sb.append("Nincs feltét");
        } else {
            sb.append(String.join(", ", toppings));
        }
        return sb.toString();
    }
}