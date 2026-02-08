package animals;

import interfaces.Eatable;
import interfaces.LocatedOnLocation;
import island.Gender;
import island.Land;
import island.Pozition;
import island.StatisticsParameters;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public abstract class Animal implements LocatedOnLocation {

    protected final Object eatingLock = new Object();
    protected final Object moveLock = new Object();
    protected final Object multiplyLock = new Object();

    protected volatile boolean isAlive = true;
    protected double saturation = getFullSaturation();
    protected volatile Pozition pozition;
    protected volatile double weight;

    @Override
    public String getVisualization() {
        return "\uD83D\uDC7D";
    }


    public <T extends Animal> void startLifeCycle() {
        int countCycles = 5;
        while (this.isAlive() && countCycles > 0) {

            Land.Location currentLocation = this.getPozition().getLand().getLocationsMap().get(this.getPozition().getIdPozition());

            if (currentLocation != null) {
                if (this.getSaturation() >= (0.7 * this.getFullSaturation())) {
                    T pair = findPair(currentLocation.listObjectsOfLocation);
                    if (pair != null) {
                        this.multiply(pair);
                    } else {
                        this.move();
                    }
                    this.looseSaturationAfterWait();
                } else {
                    Eatable food = findFood(currentLocation.listObjectsOfLocation);
                    while (food == null && this.isAlive()) {
                        if (this.getSaturation() > (this.getFullSaturation() * 0.3)) {
                            this.move();
                            currentLocation = this.getPozition().getLand().getLocationsMap().get(this.getPozition().getIdPozition());
                        } else {
                            this.looseSaturationAfterWait();
                        }
                        food = findFood(currentLocation.listObjectsOfLocation);
                    }
                    if (this.isAlive()) {
                        this.eat((LocatedOnLocation) food);
                        this.looseSaturationAfterWait();
                    } else break;
                }
            }
            countCycles--;
        }
    }

    private Eatable findFood(List list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) instanceof Eatable) {
                Eatable food = (Eatable) list.get(i);
                if (this.getFoodList().containsKey(food.getClass()) && !this.equals(food) && food.getEatenNowStatus() == false) {
                    food.setEatenNowStatus(true);
                    return food;
                }
            }
        }
        return null;
    }

    private <T extends Animal> T findPair(List list) {
        for (int i = 0; i < list.size(); i++) {
            if (this.getClass() == list.get(i).getClass()) {
                T secondAnimal = (T) list.get(i);
                if (!this.getGender().equals(secondAnimal.getGender()) && secondAnimal.isAlive()) {
                    return secondAnimal;
                }
            }
        }
        return null;
    }

    protected abstract int getSpeed();

    protected abstract int getMaxCountOnSpace();

    public abstract double getFullSaturation();

    public abstract Map<Class<? extends Eatable>, Integer> getFoodList();

    public abstract Gender getGender();

    protected Gender getRandomGender() {
        if (ThreadLocalRandom.current().nextInt(2) == 0)
            return Gender.FEMALE;
        else return Gender.MALE;
    }

    public Pozition getPozition() {
        return pozition;
    }

    public double getSaturation() {
        return saturation;
    }

    public Object getMultiplyLock() {
        return this.multiplyLock;
    }

    public void setSaturation(double saturation) {
        this.saturation = saturation;
    }

    public boolean isAlive() {
        return isAlive;
    }

    protected void setAlive(boolean isAlive) {
        this.isAlive = isAlive;
        if (!this.isAlive) {
            this.die();
        }
    }

    private void die() {

        if (this.getSaturation() == 0d) {
            if (this instanceof Eatable) {
                if (!((Eatable) this).getEatenStatus())
                    StatisticsParameters.countDie(this, "DeadHunger");
            } else StatisticsParameters.countDie(this, "DeadHunger");
        } else {
            StatisticsParameters.countDie(this);
        }

        if (this.weight > 0) {
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        this.pozition.getLand().getLocationsMap().get(this.pozition.getIdPozition()).listObjectsOfLocation.remove(this);
    }

    public void eat(LocatedOnLocation food) {

        int hash1 = System.identityHashCode(this);
        int hash2 = System.identityHashCode(food);

        LocatedOnLocation first = hash1 < hash2 ? this : food;
        LocatedOnLocation second = hash1 < hash2 ? food : this;

        synchronized (first.getEatingLock()) {
            synchronized (second.getEatingLock()) {
                if (getFoodList().containsKey(food.getClass())) {

                    int rand = ThreadLocalRandom.current().nextInt(100);
                    if (rand <= getFoodList().get(food.getClass())) {

                        ((Eatable) food).setEatenStatus(true);

                        double satiety_point = this.getFullSaturation() - this.getSaturation();
                        double curElWeight = ((Eatable) food).getElWeight();

                        if (satiety_point >= curElWeight) {
                            this.setSaturation(this.getSaturation() + curElWeight);
                            ((Eatable) food).looseWeight(curElWeight);
                        } else {
                            this.setSaturation(this.getSaturation() + satiety_point);
                            ((Eatable) food).looseWeight(satiety_point);
                        }

                        try {
                            Thread.sleep(3000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }

                }
            }
        }
        ((Eatable) food).setEatenNowStatus(false);
    }

    public abstract <T extends Animal> void multiply(T pair);

    public void looseSaturationAfterWait() {
        try {
            Thread.sleep(1000);
            this.setSaturation(this.getSaturation() * 0.7);
            if (this.getSaturation() < (getFullSaturation() * 0.001)) {
                this.setSaturation(0d);
                this.setAlive(false);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    protected void looseSaturationAfterAction(double minus) {
        if (this.getSaturation() > minus) {
            this.setSaturation(this.getSaturation() - minus);
        } else {
            this.setSaturation(0d);
            this.setAlive(false);
        }
    }

    public void move() {
        if (this.getSpeed() > 0) {
            synchronized ((this.moveLock)) {

                int countStep = ThreadLocalRandom.current().nextInt(1, this.getSpeed() + 1);

                for (int i = 0; i < countStep; i++) {
                    int curPozX = this.getPozition().getPozX();
                    int curPozY = this.getPozition().getPozY();

                    String direction = chooseDirection(curPozX, curPozY);
                    switch (direction) {
                        case "goUp":
                            curPozX = curPozX - 1;
                            break;
                        case "goRigh":
                            curPozY = curPozY + 1;
                            break;
                        case "goDown":
                            curPozX = curPozX + 1;
                            break;
                        case "goLeft":
                            curPozY = curPozY - 1;
                            break;
                        default:
                            i = countStep;
                            break;
                    }
                    if (this.getPozition().getPozX() != curPozX || this.getPozition().getPozY() != curPozY) {
                        int oldIdLocation = this.getPozition().getIdPozition();
                        int newIdLocation = this.getPozition().getIdPozitionByXY(curPozX, curPozY);
                        this.pozition.getLand().getLocationsMap().get(oldIdLocation).listObjectsOfLocation.remove(this);
                        this.pozition.getLand().getLocationsMap().get(newIdLocation).listObjectsOfLocation.add(this);
                        this.pozition = new Pozition(this.pozition.getLand(), curPozX, curPozY);
                    }
                }
                this.looseSaturationAfterAction(getFullSaturation() * 0.1);
            }
        }

    }

    private String chooseDirection(int x, int y) {
        ArrayList<String> directions = new ArrayList<>(6);
        Integer countAnimalsOnLoc = getMaxCountOnSpace();
//        isUpFree
        int idLocation = this.pozition.getIdPozition();
        if (x != 0) {
            idLocation = ((x - 1) * (this.pozition.getLand().getY()) + y) + 1;
            countAnimalsOnLoc = this.pozition.getLand().getLocationsMap().get(idLocation).countAnimalsRequestedSpecies(this.getClass());
            if (countAnimalsOnLoc < getMaxCountOnSpace())
                directions.add("goUp");
        }
//        isRightFree
        if (y != this.pozition.getLand().getY() - 1) {
            idLocation = (x * (this.pozition.getLand().getY()) + (y + 1)) + 1;
            countAnimalsOnLoc = this.pozition.getLand().getLocationsMap().get(idLocation).countAnimalsRequestedSpecies(this.getClass());
            if (countAnimalsOnLoc < getMaxCountOnSpace())
                directions.add("goRigh");
        }
//        isDownFree
        if (x != this.pozition.getLand().getX() - 1) {
            idLocation = ((x + 1) * (this.pozition.getLand().getY()) + y) + 1;
            countAnimalsOnLoc = this.pozition.getLand().getLocationsMap().get(idLocation).countAnimalsRequestedSpecies(this.getClass());
            if (countAnimalsOnLoc < getMaxCountOnSpace())
                directions.add("goDown");
        }
//        isLeftFree
        if (y != 0) {
            idLocation = (x * (this.pozition.getLand().getY()) + (y - 1)) + 1;
            countAnimalsOnLoc = this.pozition.getLand().getLocationsMap().get(idLocation).countAnimalsRequestedSpecies(this.getClass());
            if (countAnimalsOnLoc < getMaxCountOnSpace())
                directions.add("goLeft");
        }

        if (directions.size() != 0) {
            int indexDirection = ThreadLocalRandom.current().nextInt(directions.size());
            return directions.get(indexDirection);
        }

        return null;
    }

    public Object getEatingLock() {
        return eatingLock;
    }

}