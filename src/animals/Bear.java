package animals;

import interfaces.Eatable;
import island.Gender;
import island.Pozition;
import island.StatisticsParameters;

import java.util.HashMap;
import java.util.Map;

public class Bear extends Predator {

    public static final int MAX_COUNT_ON_SPACE = 5;
    public static final int SPEED = 2;
    public static final double FULL_SATURATION = 80;

    private final Gender gender;

    public static final Map<Class<? extends Eatable>, Integer> FOOD_LIST = new HashMap<>() {{
        put(Boa.class, 80);
        put(Horse.class, 40);
        put(Deer.class, 80);
        put(Rabbit.class, 80);
        put(Mouse.class, 90);
        put(Goat.class, 70);
        put(Sheep.class, 70);
        put(Boar.class, 50);
        put(Buffalo.class, 20);
        put(Duck.class, 10);
    }};

    public Bear(Pozition poz) {
        super.pozition = poz;
        super.weight = 500;
        this.gender = super.getRandomGender();
    }

    public Bear(Pozition poz, Gender gender) {
        super.pozition = poz;
        super.weight = 500;
        this.gender = gender;
    }

    @Override
    public String getVisualization() {
        return "\uD83D\uDC3B";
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
                    Bear animalChild=new Bear(getPozition());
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
