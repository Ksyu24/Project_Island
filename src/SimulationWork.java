import animals.*;
import island.Land;
import island.StatisticsParameters;
import plants.Plants;
import simulationSettings.SimulationSettings;
import systemSettings.Dictionary;
import threadTasks.AnimalLifeCyclesTask;
import threadTasks.DisplayingStatisticsTask;
import threadTasks.PlantGrowthTask;

import java.util.*;
import java.util.concurrent.*;

public class SimulationWork {
    private final ScheduledExecutorService executorService;
    private AnimalLifeCyclesTask animalTask;

    private final Land land;
    private volatile boolean isRunning = false;
    private Long simulationStopTimeSeconds = SimulationSettings.simulationStopTimeSeconds*1000;

    private static final int PLANT_GROWTH_INTERVAL = SimulationSettings.PLANT_GROWTH_INTERVAL;
    private static final int ANIMAL_LIFE_INTERVAL = SimulationSettings.ANIMAL_LIFE_INTERVAL;
    private static final int STATISTICS_INTERVAL = SimulationSettings.STATISTICS_INTERVAL;

    public SimulationWork() {

        land = new Land(SimulationSettings.islandWidth, SimulationSettings.islandLength);
        fillingIsland(land);

        executorService = Executors.newScheduledThreadPool(3);
        animalTask = new AnimalLifeCyclesTask(land);
    }

    public void startSimulationWork() {

        if (isRunning) {
            System.out.println(Dictionary.getMessageByKey("Simulation is already running!"));
            return;
        }

        isRunning=true;
        System.out.println(Dictionary.getMessageByKey("Starting simulation..."));

        ScheduledFuture<?> displayingStatisticsTask = executorService.scheduleAtFixedRate(new DisplayingStatisticsTask(land), 0, STATISTICS_INTERVAL, TimeUnit.SECONDS);
        ScheduledFuture<?> plantGrowthTask = executorService.scheduleAtFixedRate(new PlantGrowthTask(land), 1, PLANT_GROWTH_INTERVAL, TimeUnit.SECONDS);
        ScheduledFuture<?> animalLifeCycleTask = executorService.scheduleAtFixedRate(animalTask, 5, ANIMAL_LIFE_INTERVAL, TimeUnit.SECONDS);

        List<ScheduledFuture<?>> tasks = Arrays.asList(displayingStatisticsTask, plantGrowthTask, animalLifeCycleTask);

        try {
            Thread.sleep(simulationStopTimeSeconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        stopSimulation(tasks);
    }



    private void stopSimulation(List<ScheduledFuture<?>> tasks){

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println(Dictionary.getMessageByKey("Ending simulation..."));

        isRunning = false;
        animalTask.stopSimulation();

        tasks.forEach(task->task.cancel(true));
        shutdownExecutors();

        System.out.println(Dictionary.getMessageByKey("Simulation ended. Goodbye!"));

    }

    private void shutdownExecutors() {
        executorService.shutdown();

        try {
            if (!executorService.awaitTermination(5, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    private static void fillingIsland(Land land) {
        Random rnd = new Random();

        for (Map.Entry<Integer, Land.Location> entry : land.getLocationsMap().entrySet()) {
            //создание растений
            int countElements = rnd.nextInt(Plants.MAX_COUNT_ON_SPACE);
            for (int i = 0; i < countElements; i++) {
                Plants plant = new Plants(entry.getValue().getPozition());
                entry.getValue().listObjectsOfLocation.add(plant);
                StatisticsParameters.countCreation(plant);
            }

//          Создание волка
            countElements = rnd.nextInt(Wolf.MAX_COUNT_ON_SPACE);
            for (int i = 0; i < countElements; i++) {
                Wolf animal = new Wolf(entry.getValue().getPozition());
                entry.getValue().listObjectsOfLocation.add(animal);
                StatisticsParameters.countCreation(animal);
            }
//          Создание удава
            countElements = rnd.nextInt(Boa.MAX_COUNT_ON_SPACE);
            for (int i = 0; i < countElements; i++) {
                Boa animal = new Boa(entry.getValue().getPozition());
                entry.getValue().listObjectsOfLocation.add(animal);
                StatisticsParameters.countCreation(animal);
            }
//          Создание лисы
            countElements = rnd.nextInt(Fox.MAX_COUNT_ON_SPACE);
            for (int i = 0; i < countElements; i++) {
                Fox animal = new Fox(entry.getValue().getPozition());
                entry.getValue().listObjectsOfLocation.add(animal);
                StatisticsParameters.countCreation(animal);
            }

//          Создание медведя
            countElements = rnd.nextInt(Bear.MAX_COUNT_ON_SPACE);
            for (int i = 0; i < countElements; i++) {
                Bear animal = new Bear(entry.getValue().getPozition());
                entry.getValue().listObjectsOfLocation.add(animal);
                StatisticsParameters.countCreation(animal);
            }
//          Создание орела
            countElements = rnd.nextInt(Eagle.MAX_COUNT_ON_SPACE);
            for (int i = 0; i < countElements; i++) {
                Eagle animal = new Eagle(entry.getValue().getPozition());
                entry.getValue().listObjectsOfLocation.add(animal);
                StatisticsParameters.countCreation(animal);
            }
//          Создание лошади
            countElements = rnd.nextInt(Horse.MAX_COUNT_ON_SPACE);
            for (int i = 0; i < countElements; i++) {
                Horse animal = new Horse(entry.getValue().getPozition());
                entry.getValue().listObjectsOfLocation.add(animal);
                StatisticsParameters.countCreation(animal);
            }
//          Создание оленя
            countElements = rnd.nextInt(Deer.MAX_COUNT_ON_SPACE);
            for (int i = 0; i < countElements; i++) {
                Deer animal = new Deer(entry.getValue().getPozition());
                entry.getValue().listObjectsOfLocation.add(animal);
                StatisticsParameters.countCreation(animal);
            }
//          Создание кролика
            countElements = rnd.nextInt(Rabbit.MAX_COUNT_ON_SPACE);
            for (int i = 0; i < countElements; i++) {
                Rabbit animal = new Rabbit(entry.getValue().getPozition());
                entry.getValue().listObjectsOfLocation.add(animal);
                StatisticsParameters.countCreation(animal);
            }
//          Создание мыши
            countElements = rnd.nextInt(Mouse.MAX_COUNT_ON_SPACE);
            for (int i = 0; i < countElements; i++) {
                Mouse animal = new Mouse(entry.getValue().getPozition());
                entry.getValue().listObjectsOfLocation.add(animal);
                StatisticsParameters.countCreation(animal);
            }
//          Создание козы
            countElements = rnd.nextInt(Goat.MAX_COUNT_ON_SPACE);
            for (int i = 0; i < countElements; i++) {
                Goat animal = new Goat(entry.getValue().getPozition());
                entry.getValue().listObjectsOfLocation.add(animal);
                StatisticsParameters.countCreation(animal);
            }
//          Создание овцы
            countElements = rnd.nextInt(Sheep.MAX_COUNT_ON_SPACE);
            for (int i = 0; i < countElements; i++) {
                Sheep animal = new Sheep(entry.getValue().getPozition());
                entry.getValue().listObjectsOfLocation.add(animal);
                StatisticsParameters.countCreation(animal);
            }
//          Создание кабана
            countElements = rnd.nextInt(Boar.MAX_COUNT_ON_SPACE);
            for (int i = 0; i < countElements; i++) {
                Boar animal = new Boar(entry.getValue().getPozition());
                entry.getValue().listObjectsOfLocation.add(animal);
                StatisticsParameters.countCreation(animal);
            }
//          Создание буйвола
            countElements = rnd.nextInt(Buffalo.MAX_COUNT_ON_SPACE);
            for (int i = 0; i < countElements; i++) {
                Buffalo animal = new Buffalo(entry.getValue().getPozition());
                entry.getValue().listObjectsOfLocation.add(animal);
                StatisticsParameters.countCreation(animal);
            }
//          Создание утки
            countElements = rnd.nextInt(Duck.MAX_COUNT_ON_SPACE);
            for (int i = 0; i < countElements; i++) {
                Duck animal = new Duck(entry.getValue().getPozition());
                entry.getValue().listObjectsOfLocation.add(animal);
                StatisticsParameters.countCreation(animal);
            }
//          Создание гусеницы
            countElements = rnd.nextInt(Caterpillar.MAX_COUNT_ON_SPACE);
            for (int i = 0; i < countElements; i++) {
                Caterpillar animal = new Caterpillar(entry.getValue().getPozition());
                entry.getValue().listObjectsOfLocation.add(animal);
                StatisticsParameters.countCreation(animal);
            }
        }

    }

}
