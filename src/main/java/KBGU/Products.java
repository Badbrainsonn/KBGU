package KBGU;

public class Products {
    final String id;
    final String name;
    final String description;
    final double portionWeight;
    final double fats;
    final double carbs;
    final double proteins;
    final double calories;
    final double sugar;

    public Products(String id, String name, String description, double portionWeight, double fats,
                    double carbs, double proteins, double calories, double sugar) {

        this.id = id;
        this.name = name;
        this.description = description;
        this.portionWeight = portionWeight;
        this.fats = fats;
        this.carbs = carbs;
        this.proteins = proteins;
        this.calories = calories;
        this.sugar = sugar;
    }
}
