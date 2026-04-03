// 1. Creează clasa Dog:

//Atribute:
//● name
//● age

public class Dog {

    private String name;
    private int age;

    public Dog(String name, int age) {
        this.name = name;
        this.age = age;
    }

// Metode:
    public void bark() { System.out.println("Cainele " + name + " latra."); }

    public int getAgeInHumanYears() {
        return age * 7;
    }




}
