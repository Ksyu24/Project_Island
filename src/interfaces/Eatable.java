package interfaces;

public interface Eatable {
    public Double getElWeight();

    public void looseWeight(double weightMinus);

    public boolean isEaten();

    public boolean getEatenStatus();

    public void setEatenStatus(boolean isEatten);

    public boolean getEatenNowStatus();

    public void setEatenNowStatus(boolean isEattenNow);


}
