package animals;

import interfaces.Eatable;
import island.Gender;
import island.Pozition;
import island.StatisticsParameters;

import java.util.HashMap;
import java.util.Map;

public class Wolf extends Predator{

    public static final int MAX_COUNT_ON_SPACE = 30;
    public static final int SPEED = 3;
    public static final double FULL_SATURATION = 8;
    public static final Map<Class<? extends Eatable>, Integer> FOOD_LIST = new HashMap<>(){{
        put(Horse.class, 10);
        put(Deer.class, 15);
        put(Rabbit.class, 60);
        put(Mouse.class, 80);
        put(Goat.class, 60);
        put(Sheep.class, 70);
        put(Boar.class, 15);
        put(Buffalo.class, 10);
        put(Duck.class, 40);
    }};

    private final Gender gender;

    public Wolf(Pozition poz) {
        super.pozition = poz;
        super.weight = 50;
        this.gender = super.getRandomGender();
    }

    public Wolf(Pozition poz, Gender gender) {
        super.pozition = poz;
        super.weight = 50;
        this.gender = gender;
    }

    @Override
    public String getVisualization() {
        return "\uD83D\uDC3A";
    }

    @Override
    protected int getSpeed() {
        return SPEED;
    }

    @Override
    protected int getMaxCountOnSpace() {
        return MAX_COUNT_ON_SPACE;
    }

    @Override
    public double getFullSaturation() {
        return FULL_SATURATION;
    }

    @Override
    public Map<Class<? extends Eatable>, Integer> getFoodList() {
        return FOOD_LIST;
    }

    @Override
    public Gender getGender() {
        return this.gender;
    }

    @Override
    public <T extends Animal> void multiply(T pair) {
        int hash1 = System.identityHashCode(this);
        int hash2 = System.identityHashCode(pair);

        Animal first = hash1 < hash2 ? this : pair;
        Animal second = hash1 < hash2 ? pair : this;

        synchronized (first.getMultiplyLock()) {
            synchronized (second.getMultiplyLock()) {

                try {
                    Thread.sleep(2000);
                    Wolf animalChild=new Wolf(getPozition());
                    pozition.getLand().getLocationsMap().get(pozition.getIdPozition()).listObjectsOfLocation.add(animalChild);
                    StatisticsParameters.countCreation(animalChild);
                    this.looseSaturationAfterAction(this.FULL_SATURATION*0.25);
                    pair.looseSaturationAfterAction(pair.getFullSaturation()*0.25);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

}
