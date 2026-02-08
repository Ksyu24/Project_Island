package plants;

import interfaces.Eatable;
import interfaces.LocatedOnLocation;
import island.Pozition;
import island.StatisticsParameters;

public class Plants implements Eatable, LocatedOnLocation {
    private volatile double weight = 1.0;
    public static final double MAX_WEIGHT = 1.0;
    public static final int MAX_COUNT_ON_SPACE = 200;
    private final Object eatingLock = new Object();
    private final Pozition poz;

    private volatile boolean isEaten = false;
    private volatile boolean isEattenNow = false;

    public Plants(Pozition poz) {
        this.poz = poz;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }


    public void setWeight(double weight) {
        this.weight = weight;
    }


    public Object getEatingLock() {
        return eatingLock;
    }

    @Override
    public String getVisualization() {
        return "\uD83C\uDF31";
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
        if (this.isEaten && (this.weight < MAX_WEIGHT * 0.2)) {
            StatisticsParameters.countEatten(this);
            this.die();
        }
    }

    @Override
    public boolean getEatenNowStatus() {
        return isEattenNow;
    }

    @Override
    public void setEatenNowStatus(boolean isEattenNow) {
        this.isEattenNow = isEattenNow;
    }

    private void die() {
        this.poz.getLand().getLocationsMap().get(this.poz.getIdPozition()).listObjectsOfLocation.remove(this);
    }
}
