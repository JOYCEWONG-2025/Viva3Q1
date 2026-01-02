/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package viva3q1;

import java.util.HashMap;
import java.util.Map;

public class Viva3Q1 {

    // Class to represent a potion ingredient
    static class Potion {
        private String ingredient;
        private double volume;

        public Potion(String ingredient, double volume) {
            this.ingredient = ingredient;
            this.volume = volume;
        }

        public String getIngredient() {
            return ingredient;
        }

        public double getVolume() {
            return volume;
        }

        public boolean consume(double amount) {
            if (amount <= volume) {
                volume -= amount;
                System.out.println(amount + " ml of " + ingredient + " used.");
                return true;
            } else {
                System.out.println("Not enough " + ingredient + " available.");
                return false;
            }
        }

        public void addVolume(double amount) {
            volume += amount;
            System.out.println(amount + " ml of " + ingredient + " added to the container.");
        }
    }

    // Class to manage a collection of potions
    static class PotionContainer {
        private Map<String, Potion> potions;

        public PotionContainer() {
            potions = new HashMap<>();
        }

        public void addPotion(String ingredient, double volume) {
            if (potions.containsKey(ingredient)) {
                potions.get(ingredient).addVolume(volume);
            } else {
                Potion potion = new Potion(ingredient, volume);
                potions.put(ingredient, potion);
                System.out.println(volume + " ml of " + ingredient + " added to the container.");
            }
        }

        public void usePotion(String ingredient, double volume) {
            if (potions.containsKey(ingredient)) {
                potions.get(ingredient).consume(volume);
            } else {
                System.out.println(ingredient + " is not available in the container.");
            }
        }

        public double getRemainingVolume(String ingredient) {
            if (potions.containsKey(ingredient)) {
                return potions.get(ingredient).getVolume();
            }
            return 0.0;
        }

        public boolean isEnoughForPotion(double requiredUnicornTears, double requiredDragonBlood) {
            double unicornTears = potions.containsKey("Unicorn Tears") ? potions.get("Unicorn Tears").getVolume() : 0.0;
            double dragonBlood = potions.containsKey("Dragon Blood") ? potions.get("Dragon Blood").getVolume() : 0.0;
            return unicornTears >= requiredUnicornTears && dragonBlood >= requiredDragonBlood;
        }

        public void printPotions() {
            System.out.println("--- Potion Inventory ---");
            for (Potion potion : potions.values()) {
                System.out.printf("%s: %.2f ml%n", potion.getIngredient(), potion.getVolume());
            }
        }
    }

    // Main method
    public static void main(String[] args) {
        PotionContainer container = new PotionContainer();
        System.out.println("Adding potions to the container...");
        container.addPotion("Unicorn Tears", 200.0);
        container.addPotion("Dragon Blood", 150.0);
        System.out.println("Potion container successfully initialized.\n");

        System.out.println("=== Using Potions ===");
        container.usePotion("Unicorn Tears", 50.0);
        System.out.println("Remaining volume of Unicorn Tears: " + container.getRemainingVolume("Unicorn Tears") + " ml");
        container.usePotion("Dragon Blood", 30.0);
        System.out.println("Remaining volume of Dragon Blood: " + container.getRemainingVolume("Dragon Blood") + " ml");

        System.out.println("\nAttempting to use more Dragon Blood than available...");
        container.usePotion("Dragon Blood", 200.0);
        System.out.println("Remaining volume of Dragon Blood: " + container.getRemainingVolume("Dragon Blood") + " ml");

        System.out.println("\n=== Checking Potion Availability for Invisibility Draught ===");
        double requiredUnicornTears = 200.0;
        double requiredDragonBlood = 150.0;
        boolean readyForInvisibilityDraught = container.isEnoughForPotion(requiredUnicornTears, requiredDragonBlood);

        System.out.println("\nCan prepare Invisibility Draught?");
        if (readyForInvisibilityDraught) {
            System.out.println("Yes, we have enough Unicorn Tears and Dragon Blood!");
        } else {
            System.out.println("No, we do not have enough ingredients to prepare the Invisibility Draught.");
        }

        System.out.println("\nFinal state of the potion container:");
        container.printPotions();
    }
}

    
    

