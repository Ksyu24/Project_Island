package animals;

import interfaces.Eatable;
import island.Gender;
import island.Pozition;
import island.StatisticsParameters;

import java.util.HashMap;
import java.util.Map;

public class Boa extends Predator implements Eatable {

    public static final int MAX_COUNT_ON_SPACE = 30;
    public static final int SPEED = 1;
    public static final double FULL_SATURATION = 3;

    private final Gender gender;
    private volatile boolean isEaten=false;
    private volatile boolean isEattenNow = false;

    public static final Map<Class<? extends Eatable>, Integer> FOOD_LIST = new HashMap<>(){{
        put(Fox.class, 15);
        put(Rabbit.class, 20);
        put(Mouse.class, 40);
        put(Duck.class, 10);
    }};

    public Boa(Pozition poz) {
        super.pozition = poz;
        super.weight = 500;
        this.gender = super.getRandomGender();
    }

    public Boa(Pozition poz, Gender gender) {
        super.pozition = poz;
        super.weight = 500;
        this.gender = gender;
    }

    @Override
    public String getVisualization() {
        return "\uD83D\uDC0D";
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
                    Boa animalChild=new Boa(getPozition());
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

    @Override
    public Double getElWeight() {
        return this.weight;
    }

    @Override
    public void looseWeight(double weightMinus) {
        this.weight=this.weight-weightMinus;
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
        this.isEaten=isEatten;
        if(this.isEaten && this.isAlive){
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
