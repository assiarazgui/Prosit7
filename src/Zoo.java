package tn.esprit.gestion.entities;

import java.util.ArrayList;
import java.util.List;

public class Zoo {
    private String name;
    private int capacity;
    private List<Animal> animals;

    public Zoo(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
        animals = new ArrayList<>();
    }

    // Instruction 32, 33, 34
    public void addAnimal(Animal animal) throws ZooFullException, InvalidAgeException {
        if (animals.size() >= capacity) {
            throw new ZooFullException("Le zoo est plein, impossible d’ajouter un nouvel animal.");
        }
        if (animal.getAge() < 0) {
            throw new InvalidAgeException("Âge d’animal invalide : l’âge ne peut pas être négatif.");
        }
        animals.add(animal);
        System.out.println(animal.getName() + " a été ajouté au zoo.");
    }

    public int getTotalAnimals() {
        return animals.size();
    }

    public void displayAnimals() {
        System.out.println("Animaux dans le zoo :");
        for (Animal a : animals) {
            System.out.println(a);
        }
    }
}
