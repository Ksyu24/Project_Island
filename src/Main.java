import simulationSettings.SimulationSettings;
import systemSettings.Dictionary;
import systemSettings.Languages;
import systemSettings.SystemSettings;

import java.util.*;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static boolean isRunning = true;

    public static void main(String[] args) {
        getMenu();
    }

    public static void getMenu() {
        while (isRunning) {
            System.out.println(
                    Dictionary.getMessageByKey("MENU") + "\n" +
                            Dictionary.getMessageByKey("1. Start simulation") + "\n" +
                            Dictionary.getMessageByKey("2. Display simulation settings") + "\n" +
                            Dictionary.getMessageByKey("3. Configure simulation") + "\n" +
                            Dictionary.getMessageByKey("4. System settings") + "\n" +
                            Dictionary.getMessageByKey("5. Exit")
            );
            System.out.print(Dictionary.getMessageByKey("Enter menu item: "));

            Scanner scanner = new Scanner(System.in);
            String point = scanner.nextLine();

            switch (point) {
                case "1" -> startSimulation();
                case "2" -> displaySimulationSettings();
                case "3" -> configureSimulation();
                case "4" -> configureSystem();
                case "5" -> completeProgram();
                default -> printError();
            }
        }

    }

    private static void startSimulation() {
        SimulationWork simulationWork = new SimulationWork();
        simulationWork.startSimulationWork();
    }

    private static void displaySimulationSettings() {
        System.out.println(
                Dictionary.getMessageByKey("SYSTEM SETTINGS") + "\n" +
                        Dictionary.getMessageByKey("Language: ") + SystemSettings.language.toString() + "\n" +
                        "\n" +
                Dictionary.getMessageByKey("SIMULATION SETTINGS") + "\n" +
                        Dictionary.getMessageByKey("Island length: ") + SimulationSettings.islandLength + "\n" +
                        Dictionary.getMessageByKey("Island width: ") + SimulationSettings.islandWidth + "\n" +
                        Dictionary.getMessageByKey("Display animals by species: ") + SimulationSettings.isDrawAnimalSpecies + "\n" +
                        Dictionary.getMessageByKey("Display all animals: ") + SimulationSettings.isDrawAllAnimal + "\n" +
                        Dictionary.getMessageByKey("Simulation running time in seconds: ") + SimulationSettings.simulationStopTimeSeconds + "\n" +
                        Dictionary.getMessageByKey("Break time between plant growth tasks in seconds: ") + SimulationSettings.PLANT_GROWTH_INTERVAL + "\n" +
                        Dictionary.getMessageByKey("The time between tasks in the animal's life cycle in seconds: ") + SimulationSettings.ANIMAL_LIFE_INTERVAL + "\n" +
                        Dictionary.getMessageByKey("Break time between statistics output tasks in seconds: ") + SimulationSettings.STATISTICS_INTERVAL
        );
    }

    private static void configureSystem() {
        boolean isExit = false;
        while (!isExit) {

            System.out.println(
                    Dictionary.getMessageByKey("SYSTEM CONFIGURATION") + "\n" +
                            Dictionary.getMessageByKey("1. Select language") + "\n" +
                            Dictionary.getMessageByKey("2. Exit")
            );
            System.out.print(Dictionary.getMessageByKey("Enter item: "));

            Scanner scanner = new Scanner(System.in);
            String point = scanner.nextLine();

            switch (point) {
                case "1" -> selectLanguage();
                case "2" -> isExit = true;
                default -> printError();
            }
        }
    }

    private static void selectLanguage() {
        boolean isExit = false;
        while (!isExit) {

            System.out.println(
                    Dictionary.getMessageByKey("SELECT LANGUAGE") + "\n" +
                            Dictionary.getMessageByKey("1. English") + "\n" +
                            Dictionary.getMessageByKey("2. Russian") + "\n" +
                            Dictionary.getMessageByKey("3. Exit")
            );
            System.out.print(Dictionary.getMessageByKey("Enter item: "));

            Scanner scanner = new Scanner(System.in);
            String point = scanner.nextLine();

            switch (point) {
                case "1" -> {
                    SystemSettings.language = Languages.ENGLISH;
                    Dictionary.updateDictionary();
                }
                case "2" -> {
                    SystemSettings.language = Languages.RUSSIAN;
                    Dictionary.updateDictionary();
                }
                case "3" -> isExit = true;
                default -> printError();
            }
        }
    }

    private static void printError() {
        System.out.println(Dictionary.getMessageByKey("Enter an existing menu item!"));
    }

    private static void completeProgram() {
        isRunning = false;
    }


    private static void configureSimulation() {
        boolean isExit = false;
        while (!isExit) {

            System.out.println(
                    Dictionary.getMessageByKey("SIMULATION CONFIGURATION") + "\n" +
                            Dictionary.getMessageByKey("1. Set island size") + "\n" +
                            Dictionary.getMessageByKey("2. Configure display and statistics") + "\n" +
                            Dictionary.getMessageByKey("3. Set simulation time") + "\n" +
                            Dictionary.getMessageByKey("4. Adjust task intervals") + "\n" +
                            Dictionary.getMessageByKey("5. Exit")
            );
            System.out.print(Dictionary.getMessageByKey("Enter item: "));

            Scanner scanner = new Scanner(System.in);
            String point = scanner.nextLine();

            switch (point) {
                case "1" -> changeIslandSize();
                case "2" -> configureDisplayStatistics();
                case "3" -> setSimulationTime();
                case "4" -> changeTimeBetweenTasks();
                case "5" -> isExit = true;
                default -> printError();
            }

        }

    }

    private static void changeTimeBetweenTasks() {
        boolean isOk = false;
        while (!isOk) {
            System.out.println(
                    Dictionary.getMessageByKey("SETTING INTERVALS BETWEEN TASKS IN SECONDS") + "\n" +
                            Dictionary.getMessageByKey("1. Change the interval in plant growth") + "\n" +
                            Dictionary.getMessageByKey("2. Change the interval in the life activity of animals") + "\n" +
                            Dictionary.getMessageByKey("3. Change the interval in statistics output") + "\n" +
                            Dictionary.getMessageByKey("4. Close")
            );
            System.out.print(Dictionary.getMessageByKey("Enter item: "));

            Scanner scanner = new Scanner(System.in);
            String point = scanner.nextLine();

            switch (point) {
                case "1" -> changeIntervalPlantGrowth();
                case "2" -> changeIntervalLifeActivityAnimals();
                case "3" -> changeIntervalStatisticsOutput();
                case "4" -> isOk = true;
                default -> printError();
            }
        }
    }


    private static void changeIntervalPlantGrowth() {
        Scanner scanner = new Scanner(System.in);
        Integer time = enterValue(scanner, "Enter the plant growth period in seconds: ");
        if (time != null) {
            SimulationSettings.PLANT_GROWTH_INTERVAL = time;
            System.out.println("\u001B[32m" + Dictionary.getMessageByKey("Parameter changed successfully!") + "\u001B[0m");
        }
    }

    private static void changeIntervalLifeActivityAnimals() {
        Scanner scanner = new Scanner(System.in);
        Integer time = enterValue(scanner, "Enter the periodicity of animal activity in seconds: ");
        if (time != null) {
            SimulationSettings.ANIMAL_LIFE_INTERVAL = time;
            System.out.println("\u001B[32m" + Dictionary.getMessageByKey("Parameter changed successfully!") + "\u001B[0m");
        }
    }

    private static void changeIntervalStatisticsOutput() {
        Scanner scanner = new Scanner(System.in);
        Integer time = enterValue(scanner, "Enter the frequency of statistics output in seconds: ");
        if (time != null) {
            SimulationSettings.STATISTICS_INTERVAL = time;
            System.out.println("\u001B[32m" + Dictionary.getMessageByKey("Parameter changed successfully!") + "\u001B[0m");
        }
    }

    private static void setSimulationTime() {
        boolean isOk = false;
        while (!isOk) {
            System.out.println(
                    Dictionary.getMessageByKey("SETTING UP SIMULATION EXECUTION TIME") + "\n" +
                            Dictionary.getMessageByKey("1. Сhange the simulation execution time") + "\n" +
                            Dictionary.getMessageByKey("2. Close")
            );
            System.out.print(Dictionary.getMessageByKey("Enter item: "));

            Scanner scanner = new Scanner(System.in);
            String point = scanner.nextLine();

            switch (point) {
                case "1" -> changeSimulationExecutionTime();
                case "2" -> isOk = true;
                default -> printError();
            }
        }
    }

    private static void changeSimulationExecutionTime() {
        Scanner scanner = new Scanner(System.in);
        Long time = enterValueLong(scanner, "Enter the simulation execution time in seconds: ");
        if (time != null) {
            SimulationSettings.simulationStopTimeSeconds = time;
            System.out.println("\u001B[32m" + Dictionary.getMessageByKey("Parameter changed successfully!") + "\u001B[0m");
        }
    }

    private static Long enterValueLong(Scanner scanner, String message) {

        Long value = null;
        boolean isOk = false;

        while (!isOk) {
            System.out.print(Dictionary.getMessageByKey(message));
            String valueText = scanner.nextLine();
            try {
                value = Long.parseLong(valueText);
                if (value < 1) {
                    System.out.println(Dictionary.getMessageByKey("The value must be greater than 0!"));
                    value = null;
                    isOk = selectActionValueNotOk(scanner);
                } else isOk = true;
            } catch (NumberFormatException e) {
                System.out.println(Dictionary.getMessageByKey("Incorrect format entered!"));
                value = null;
                isOk = selectActionValueNotOk(scanner);
            }
        }
        return value;
    }


    private static void configureDisplayStatistics() {
        boolean isOk = false;
        while (!isOk) {
            System.out.println(
                    Dictionary.getMessageByKey("SETTING UP THE STATISTICS VISUALIZATION OUTPUT") + "\n" +
                            Dictionary.getMessageByKey("1. Visualization by animal species") + "\n" +
                            Dictionary.getMessageByKey("2. Visualization of all animals on the island") + "\n" +
                            Dictionary.getMessageByKey("3. Close")
            );
            System.out.print(Dictionary.getMessageByKey("Enter item: "));

            Scanner scanner = new Scanner(System.in);
            String point = scanner.nextLine();

            switch (point) {
                case "1" -> visualizationByAnimalSpecies();
                case "2" -> visualizationOfAllAnimals();
                case "3" -> isOk = true;
                default -> printError();
            }
        }
    }

    private static void visualizationByAnimalSpecies() {
        boolean isOk = false;
        while (!isOk) {
            System.out.println(
                    Dictionary.getMessageByKey("Display statistics visualization by animal species?") + "\n" +
                            Dictionary.getMessageByKey("1. Yes") + "\n" +
                            Dictionary.getMessageByKey("2. No") + "\n" +
                            Dictionary.getMessageByKey("3. Close")
            );
            System.out.print(Dictionary.getMessageByKey("Enter item: "));

            Scanner scanner = new Scanner(System.in);
            String point = scanner.nextLine();

            switch (point) {
                case "1" -> {
                    SimulationSettings.isDrawAnimalSpecies = true;
                    System.out.println("\u001B[32m" + Dictionary.getMessageByKey("Parameter changed successfully!") + "\u001B[0m");
                }
                case "2" -> {
                    SimulationSettings.isDrawAnimalSpecies = false;
                    System.out.println("\u001B[32m" + Dictionary.getMessageByKey("Parameter changed successfully!") + "\u001B[0m");
                }
                case "3" -> isOk = true;
                default -> printError();
            }
        }
    }

    private static void visualizationOfAllAnimals() {
        boolean isOk = false;
        while (!isOk) {
            System.out.println(
                    Dictionary.getMessageByKey("Display statistics visualization for all animals on the island?") + "\n" +
                            Dictionary.getMessageByKey("1. Yes") + "\n" +
                            Dictionary.getMessageByKey("2. No") + "\n" +
                            Dictionary.getMessageByKey("3. Close")
            );
            System.out.print(Dictionary.getMessageByKey("Enter item: "));

            Scanner scanner = new Scanner(System.in);
            String point = scanner.nextLine();

            switch (point) {
                case "1" -> {
                    SimulationSettings.isDrawAllAnimal = true;
                    System.out.println("\u001B[32m" + Dictionary.getMessageByKey("Parameter changed successfully!") + "\u001B[0m");
                }
                case "2" -> {
                    SimulationSettings.isDrawAllAnimal = false;
                    System.out.println("\u001B[32m" + Dictionary.getMessageByKey("Parameter changed successfully!") + "\u001B[0m");
                }
                case "3" -> isOk = true;
                default -> printError();
            }
        }
    }

    private static void changeIslandSize() {
        boolean isOk = false;
        while (!isOk) {
            System.out.println(
                    Dictionary.getMessageByKey("SETTING THE ISLAND SIZE") + "\n" +
                            Dictionary.getMessageByKey("1. Set the width of the island") + "\n" +
                            Dictionary.getMessageByKey("2. Set the length of the island") + "\n" +
                            Dictionary.getMessageByKey("3. Close")
            );
            System.out.print(Dictionary.getMessageByKey("Enter item: "));

            Scanner scanner = new Scanner(System.in);
            String point = scanner.nextLine();

            switch (point) {
                case "1" -> {
                    Integer width = enterValue(scanner, "Enter the width of the island: ");
                    if (width != null) {
                        SimulationSettings.islandWidth = width;
                        System.out.println("\u001B[32m" + Dictionary.getMessageByKey("Parameter changed successfully!") + "\u001B[0m");
                    }
                }
                case "2" -> {
                    Integer length = enterValue(scanner, "Enter the length of the island: ");
                    if (length != null) {
                        SimulationSettings.islandLength = length;
                        System.out.println("\u001B[32m" + Dictionary.getMessageByKey("Parameter changed successfully!") + "\u001B[0m");
                    }
                }
                case "3" -> isOk = true;
                default -> printError();
            }
        }
    }

    private static Integer enterValue(Scanner scanner, String message) {

        Integer value = null;
        boolean isOk = false;

        while (!isOk) {
            System.out.print(Dictionary.getMessageByKey(message));
            String valueText = scanner.nextLine();
            try {
                value = Integer.parseInt(valueText);
                if (value < 1) {
                    System.out.println(Dictionary.getMessageByKey("The value must be greater than 0!"));
                    value = null;
                    isOk = selectActionValueNotOk(scanner);
                } else isOk = true;
            } catch (NumberFormatException e) {
                System.out.println(Dictionary.getMessageByKey("Incorrect format entered!"));
                value = null;
                isOk = selectActionValueNotOk(scanner);
            }
        }
        return value;
    }

    private static boolean selectActionValueNotOk(Scanner scanner) {
        boolean isOk = false;
        boolean exit = false;

        while (!exit) {
            System.out.println(Dictionary.getMessageByKey("Select action"));
            System.out.println(Dictionary.getMessageByKey("1. Re-enter"));
            System.out.println(Dictionary.getMessageByKey("2. Close"));

            System.out.print(Dictionary.getMessageByKey("Enter item: "));

            String point = scanner.nextLine();

            switch (point) {
                case "1" -> {
                    isOk = false;
                    exit = true;
                }
                case "2" -> {
                    isOk = true;
                    exit = true;
                }
                default -> {
                    printError();
                }
            }
        }
        return isOk;
    }


    private static boolean menuError() {
        boolean isOk = false;

        System.out.println(
                Dictionary.getMessageByKey("Select action") + "\n" +
                        Dictionary.getMessageByKey("1. Try again") + "\n" +
                        Dictionary.getMessageByKey("2. Close simulation settings")
        );
        System.out.print(Dictionary.getMessageByKey("Enter item: "));


        Scanner scanner = new Scanner(System.in);
        String point = scanner.nextLine();
        switch (point) {
            case "1" -> isOk = false;
            case "2" -> isOk = true;
            default -> menuError();
        }
        return isOk;
    }

}