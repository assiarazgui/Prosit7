package tn.esprit.gestion.main;

import tn.esprit.gestion.entities.*;

public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("Zoo City", 3); // capacité réduite pour test

        Animal animal1 = new Animal("Nemo", 2, "Fish");
        Animal animal2 = new Animal("Leo", -1, "Lion"); // âge invalide
        Animal animal3 = new Animal("Flipper", 5, "Dolphin");
        Animal animal4 = new Animal("Pingu", 3, "Penguin");

        Animal[] animalsToAdd = {animal1, animal2, animal3, animal4};

        for (Animal a : animalsToAdd) {
            try {
                zoo.addAnimal(a);
            } catch (ZooFullException | InvalidAgeException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
            System.out.println("Nombre total d’animaux : " + zoo.getTotalAnimals());
        }

        zoo.displayAnimals();
    }
}
