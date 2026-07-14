
import java.util.ArrayList;
import java.util.List;
class Bird {
    String name;
    public Bird(String name) {
        this.name = name;
    }
    public void eat() {
        System.out.println(name + " is eating.");
    }
}
    interface FlyingBird {
    void fly();
    }
    class Sparrow extends Bird implements FlyingBird {
    public Sparrow(String name) {
        super(name);
    }
    @Override
    public void fly() {
        System.out.println(name + " is flying.");
    }
}
class Penguin extends Bird {
    public Penguin(String name) {
        super(name);
    }

    public void swim() {
        System.out.println(name + " is swimming.");
    }
}
public class LSP {
    public static void main(String[] args) {
        List<Bird> allBirds = new ArrayList<>();
        allBirds.add(new Sparrow("Sparrow"));
        allBirds.add(new Penguin("Ostrich"));
        for (Bird bird : allBirds) {
            bird.eat();
        }
        List<FlyingBird> flyingBirds = new ArrayList<>();
        flyingBirds.add(new Sparrow("Sparrow"));
        for (FlyingBird flyer : flyingBirds) {
            flyer.fly();
        }
    }
}