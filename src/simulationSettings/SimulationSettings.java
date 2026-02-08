package simulationSettings;

public class SimulationSettings {
    //размер острова
    public static Integer islandWidth = 3;
    public static Integer islandLength = 4;

    // отображение острова
    public static Boolean isDrawAnimalSpecies = false;
    public static Boolean isDrawAllAnimal = true;

    // время остановки симуляции
    public static Long simulationStopTimeSeconds = 300L;

    // время перерыва между задачами в секундах
    public static Integer PLANT_GROWTH_INTERVAL = 5;
    public static Integer ANIMAL_LIFE_INTERVAL = 40;
    public static Integer STATISTICS_INTERVAL = 60;

}
