package island;

public class Pozition {

    private Integer pozX;
    private Integer pozY;
    private Land land;

    public Pozition(int pozX, int pozY) {
        this.pozX = pozX;
        this.pozY = pozY;
    }

    public Pozition(Land land, int pozX, int pozY) {
        this.pozX = pozX;
        this.pozY = pozY;
        this.land = land;
    }


    public Integer getPozX() {
        return pozX;
    }

    public Integer getPozY() {
        return pozY;
    }

    public Land getLand() {
        return land;
    }

    public Integer getIdPozition() {
        return ((this.pozX * (this.land.getY()) + this.pozY) + 1);
    }

    public Integer getIdPozitionByXY(Integer x, Integer y) {
        return ((x * (this.land.getY()) + y) + 1);
    }

    public static Integer getIdPozitionByXYLand(Land land, Integer x, Integer y) {
        return ((x * (land.getY()) + y) + 1);
    }

    public static Integer getIdPozitionInMass(Integer numberColumns, Integer rowIndex, Integer columnIndex) {
        return ((rowIndex * (numberColumns) + columnIndex) + 1);
    }
}
