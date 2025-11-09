package tn.esprit.gestion.entities;

public class Animal {
    protected String name;
    protected int age;
    protected String species;

    public Animal() {}

    public Animal(String name, int age, String species) {
        this.name = name;
        this.age = age;
        this.species = species;
    }


    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getSpecies() {
        return species;
    }

    @Override
    public String toString() {
        return "Animal [Nom=" + name + ", Age=" + age + ", Espèce=" + species + "]";
    }
}
