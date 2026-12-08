import itumulator.simulator.Actor;
import itumulator.world.World;
import java.util.Random;

class Cadaver implements Consumable, Actor {
    private int age;
    private int deathAge;
    private double ENERGYRETURN;
    private final World world;
    private Fungus funguy;
    private Animal animal;

    public Cadaver(World world, Animal animal) {
        this.world = world;
        ENERGYRETURN = animal.getStrength() * 10;
        this.age = 0;
        this.deathAge = 10 + new Random().nextInt(-4, 4);
        this.funguy = null;
        this.animal = animal;
    }

    public Cadaver(World world, Animal animal, Fungus funguy) {
        this.world = world;
        ENERGYRETURN = animal.getStrength() * 10;
        this.age = 0;
        this.deathAge = 20 + new Random().nextInt(-4, 4);
        this.funguy = funguy;
        this.animal = animal;
    }

    public void setFungus(Fungus funguy) {
        this.funguy = funguy;
    }

    public void eat() {
        die();
    }

    public double energyReturn() {
        return ENERGYRETURN;
    }

    public void die() {
        world.delete(this);
        if (funguy != null) new Fungus(world, animal).place();
    }

    @Override
    public void act(World world) {
        if (ENERGYRETURN - age * 2 >= 0) ENERGYRETURN -= age * 2;
        if (age >= deathAge) die();
        age += (funguy != null) ? 1 : 2;
    }
}
