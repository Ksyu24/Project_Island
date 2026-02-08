package threadTasks;

import island.Land;
import island.StatisticsParameters;
import plants.Plants;

import java.util.Random;

public class PlantGrowthTask implements Runnable {
    private Land land;

    public PlantGrowthTask(Land land) {
        this.land = land;
    }

    @Override
    public void run() {
        Random rnd = new Random();
        int x = rnd.nextInt(land.getX());
        int y = rnd.nextInt(land.getY());

        int idLocation = (x * (land.getY()) + y) + 1;

        if (land.getLocationsMap().get(idLocation).getCountPlant() < Plants.MAX_COUNT_ON_SPACE) {
            Plants plant = new Plants(land.getLocationsMap().get(idLocation).getPozition());
            land.getLocationsMap().get(idLocation).listObjectsOfLocation.add(plant);
            StatisticsParameters.countCreation(plant);
        }

    }
}
