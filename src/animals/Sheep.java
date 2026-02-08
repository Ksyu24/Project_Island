package animals;

import interfaces.Eatable;
import island.Gender;
import island.Pozition;
import island.StatisticsParameters;
import plants.Plants;

import java.util.HashMap;
import java.util.Map;

public class Sheep extends Herbivore {

    public static final int MAX_COUNT_ON_SPACE = 140;
    public static final int SPEED = 3;
    public static final double FULL_SATURATION = 15;
    public static final Map<Class<? extends Eatable>, Integer> FOOD_LIST = new HashMap<>() {{
        put(Plants.class, 100);
    }};

    private final Gender gender;
    private volatile boolean isEaten = false;
    private volatile boolean isEattenNow = false;

    public Sheep(Pozition poz) {
        super.pozition = poz;
        super.weight = 70;
        this.gender = super.getRandomGender();
    }

    public Sheep(Pozition poz, Gender gender) {
        super.pozition = poz;
        super.weight = 70;
        this.gender = gender;
    }

    @Override
    public String getVisualization() {
        return "\uD83D\uDC11";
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
                    Sheep animalChild = new Sheep(getPozition());
                    pozition.getLand().getLocationsMap().get(pozition.getIdPozition()).listObjectsOfLocation.add(animalChild);
                    StatisticsParameters.countCreation(animalChild);
                    this.looseSaturationAfterAction(this.FULL_SATURATION * 0.25);
                    pair.looseSaturationAfterAction(pair.getFullSaturation() * 0.25);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    @Override
    public Double getElWeight() {
        return this.weight;
    }

    @Override
    public void looseWeight(double weightMinus) {
        this.weight = this.weight - weightMinus;
    }

    @Override
    public boolean isEaten() {
        return this.isEaten;
    }

    @Override
    public boolean getEatenStatus() {
        return this.isEaten;
    }

    @Override
    public void setEatenStatus(boolean isEatten) {
        this.isEaten = isEatten;
        if (this.isEaten && this.isAlive) {
            StatisticsParameters.countEatten(this);
            this.setAlive(false);
        }
    }

    @Override
    public boolean getEatenNowStatus() {
        return isEattenNow;
    }

    @Override
    public void setEatenNowStatus(boolean isEattenNow) {
        this.isEattenNow=isEattenNow;
    }

}
