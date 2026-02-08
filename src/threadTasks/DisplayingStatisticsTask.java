package threadTasks;

import interfaces.LocatedOnLocation;
import island.Land;
import island.Pozition;
import island.StatisticsParameters;
import simulationSettings.SimulationSettings;
import systemSettings.Dictionary;
import systemSettings.Languages;
import systemSettings.SystemSettings;

import java.util.*;

public class DisplayingStatisticsTask implements Runnable {
    Land land;

    public DisplayingStatisticsTask(Land land) {
        this.land = land;
    }

    @Override
    public void run() {

        System.out.println(
                "\n\n\n-------------------------------------------------------------------\n" +
                        Dictionary.getMessageByKey("STATISTICS") + "\n" +
                        Dictionary.getMessageByKey("Total animals: ") + StatisticsParameters.animalsAll + ";\n" +
                        Dictionary.getMessageByKey("Dead animals: ") + StatisticsParameters.animalsDead + ";\n" +
                        Dictionary.getMessageByKey("Eaten animals: ") + StatisticsParameters.animalsEaten + ";\n" +
                        Dictionary.getMessageByKey("Animals died from hunger: ") + StatisticsParameters.animalsDeadHunger + ";\n" +
                        Dictionary.getMessageByKey("Living animals: ") + StatisticsParameters.animalsAlive + ";\n" +
                        Dictionary.getMessageByKey("Total wolves: ") + StatisticsParameters.wolfAll + ";\n" +
                        Dictionary.getMessageByKey("Dead wolves: ") + StatisticsParameters.wolfDead + ";\n" +
                        Dictionary.getMessageByKey("Eaten wolves: ") + StatisticsParameters.wolfEaten + ";\n" +
                        Dictionary.getMessageByKey("Wolves died from hunger: ") + StatisticsParameters.wolfDeadHunger + ";\n" +
                        Dictionary.getMessageByKey("Living wolves: ") + StatisticsParameters.wolfAlive + ";\n" +
                        Dictionary.getMessageByKey("Total boas: ") + StatisticsParameters.boaAll + ";\n" +
                        Dictionary.getMessageByKey("Dead boas: ") + StatisticsParameters.boaDead + ";\n" +
                        Dictionary.getMessageByKey("Eaten boas: ") + StatisticsParameters.boaEaten + ";\n" +
                        Dictionary.getMessageByKey("Boas died from hunger: ") + StatisticsParameters.boaDeadHunger + ";\n" +
                        Dictionary.getMessageByKey("Living boas: ") + StatisticsParameters.boaAlive + ";\n" +
                        Dictionary.getMessageByKey("Total foxes: ") + StatisticsParameters.foxAll + ";\n" +
                        Dictionary.getMessageByKey("Dead foxes: ") + StatisticsParameters.foxDead + ";\n" +
                        Dictionary.getMessageByKey("Eaten foxes: ") + StatisticsParameters.foxEaten + ";\n" +
                        Dictionary.getMessageByKey("Foxes died from hunger: ") + StatisticsParameters.foxDeadHunger + ";\n" +
                        Dictionary.getMessageByKey("Living foxes: ") + StatisticsParameters.foxAlive + ";\n" +
                        Dictionary.getMessageByKey("Total bears: ") + StatisticsParameters.bearAll + ";\n" +
                        Dictionary.getMessageByKey("Dead bears: ") + StatisticsParameters.bearDead + ";\n" +
                        Dictionary.getMessageByKey("Eaten bears: ") + StatisticsParameters.bearEaten + ";\n" +
                        Dictionary.getMessageByKey("Bears died from hunger: ") + StatisticsParameters.bearDeadHunger + ";\n" +
                        Dictionary.getMessageByKey("Living bears: ") + StatisticsParameters.bearAlive + ";\n" +
                        Dictionary.getMessageByKey("Total eagles: ") + StatisticsParameters.eagleAll + ";\n" +
                        Dictionary.getMessageByKey("Dead eagles: ") + StatisticsParameters.eagleDead + ";\n" +
                        Dictionary.getMessageByKey("Eaten eagles: ") + StatisticsParameters.eagleEaten + ";\n" +
                        Dictionary.getMessageByKey("Eagles died from hunger: ") + StatisticsParameters.eagleDeadHunger + ";\n" +
                        Dictionary.getMessageByKey("Living eagles: ") + StatisticsParameters.eagleAlive + ";\n" +
                        Dictionary.getMessageByKey("Total horses: ") + StatisticsParameters.horseAll + ";\n" +
                        Dictionary.getMessageByKey("Dead horses: ") + StatisticsParameters.horseDead + ";\n" +
                        Dictionary.getMessageByKey("Eaten horses: ") + StatisticsParameters.horseEaten + ";\n" +
                        Dictionary.getMessageByKey("Horses died from hunger: ") + StatisticsParameters.horseDeadHunger + ";\n" +
                        Dictionary.getMessageByKey("Living horses: ") + StatisticsParameters.horseAlive + ";\n" +
                        Dictionary.getMessageByKey("Total deer: ") + StatisticsParameters.deerAll + ";\n" +
                        Dictionary.getMessageByKey("Dead deer: ") + StatisticsParameters.deerDead + ";\n" +
                        Dictionary.getMessageByKey("Eaten deer: ") + StatisticsParameters.deerEaten + ";\n" +
                        Dictionary.getMessageByKey("Deer died from hunger: ") + StatisticsParameters.deerDeadHunger + ";\n" +
                        Dictionary.getMessageByKey("Living deer: ") + StatisticsParameters.deerAlive + ";\n" +
                        Dictionary.getMessageByKey("Total rabbits: ") + StatisticsParameters.rabbitAll + ";\n" +
                        Dictionary.getMessageByKey("Dead rabbits: ") + StatisticsParameters.rabbitDead + ";\n" +
                        Dictionary.getMessageByKey("Eaten rabbits: ") + StatisticsParameters.rabbitEaten + ";\n" +
                        Dictionary.getMessageByKey("Rabbits died from hunger: ") + StatisticsParameters.rabbitDeadHunger + ";\n" +
                        Dictionary.getMessageByKey("Living rabbits: ") + StatisticsParameters.rabbitAlive + ";\n" +
                        Dictionary.getMessageByKey("Total mice: ") + StatisticsParameters.mouseAll + ";\n" +
                        Dictionary.getMessageByKey("Dead mice: ") + StatisticsParameters.mouseDead + ";\n" +
                        Dictionary.getMessageByKey("Eaten mice: ") + StatisticsParameters.mouseEaten + ";\n" +
                        Dictionary.getMessageByKey("Mice died from hunger: ") + StatisticsParameters.mouseDeadHunger + ";\n" +
                        Dictionary.getMessageByKey("Living mice: ") + StatisticsParameters.mouseAlive + ";\n" +
                        Dictionary.getMessageByKey("Total goats: ") + StatisticsParameters.goatAll + ";\n" +
                        Dictionary.getMessageByKey("Dead goats: ") + StatisticsParameters.goatDead + ";\n" +
                        Dictionary.getMessageByKey("Eaten goats: ") + StatisticsParameters.goatEaten + ";\n" +
                        Dictionary.getMessageByKey("Goats died from hunger: ") + StatisticsParameters.goatDeadHunger + ";\n" +
                        Dictionary.getMessageByKey("Living goats: ") + StatisticsParameters.goatAlive + ";\n" +
                        Dictionary.getMessageByKey("Total sheep: ") + StatisticsParameters.sheepAll + ";\n" +
                        Dictionary.getMessageByKey("Dead sheep: ") + StatisticsParameters.sheepDead + ";\n" +
                        Dictionary.getMessageByKey("Eaten sheep: ") + StatisticsParameters.sheepEaten + ";\n" +
                        Dictionary.getMessageByKey("Sheep died from hunger: ") + StatisticsParameters.sheepDeadHunger + ";\n" +
                        Dictionary.getMessageByKey("Living sheep: ") + StatisticsParameters.sheepAlive + ";\n" +
                        Dictionary.getMessageByKey("Total boars: ") + StatisticsParameters.boarAll + ";\n" +
                        Dictionary.getMessageByKey("Dead boars: ") + StatisticsParameters.boarDead + ";\n" +
                        Dictionary.getMessageByKey("Eaten boars: ") + StatisticsParameters.boarEaten + ";\n" +
                        Dictionary.getMessageByKey("Boars died from hunger: ") + StatisticsParameters.boarDeadHunger + ";\n" +
                        Dictionary.getMessageByKey("Living boars: ") + StatisticsParameters.boarAlive + ";\n" +
                        Dictionary.getMessageByKey("Total buffalo: ") + StatisticsParameters.buffaloAll + ";\n" +
                        Dictionary.getMessageByKey("Dead buffalo: ") + StatisticsParameters.buffaloDead + ";\n" +
                        Dictionary.getMessageByKey("Eaten buffalo: ") + StatisticsParameters.buffaloEaten + ";\n" +
                        Dictionary.getMessageByKey("Buffalo died from hunger: ") + StatisticsParameters.buffaloDeadHunger + ";\n" +
                        Dictionary.getMessageByKey("Living buffalo: ") + StatisticsParameters.buffaloAlive + ";\n" +
                        Dictionary.getMessageByKey("Total ducks: ") + StatisticsParameters.duckAll + ";\n" +
                        Dictionary.getMessageByKey("Dead ducks: ") + StatisticsParameters.duckDead + ";\n" +
                        Dictionary.getMessageByKey("Eaten ducks: ") + StatisticsParameters.duckEaten + ";\n" +
                        Dictionary.getMessageByKey("Ducks died from hunger: ") + StatisticsParameters.duckDeadHunger + ";\n" +
                        Dictionary.getMessageByKey("Living ducks: ") + StatisticsParameters.duckAlive + ";\n" +
                        Dictionary.getMessageByKey("Total caterpillars: ") + StatisticsParameters.caterpillarAll + ";\n" +
                        Dictionary.getMessageByKey("Dead caterpillars: ") + StatisticsParameters.caterpillarDead + ";\n" +
                        Dictionary.getMessageByKey("Eaten caterpillars: ") + StatisticsParameters.caterpillarEaten + ";\n" +
                        Dictionary.getMessageByKey("Caterpillars died from hunger: ") + StatisticsParameters.caterpillarDeadHunger + ";\n" +
                        Dictionary.getMessageByKey("Living caterpillars: ") + StatisticsParameters.caterpillarAlive + ";\n" +
                        Dictionary.getMessageByKey("Total other animals: ") + StatisticsParameters.otherAll + ";\n" +
                        Dictionary.getMessageByKey("Dead other animals: ") + StatisticsParameters.otherDead + ";\n" +
                        Dictionary.getMessageByKey("Eaten other animals: ") + StatisticsParameters.otherEaten + ";\n" +
                        Dictionary.getMessageByKey("Other animals died from hunger: ") + StatisticsParameters.otherDeadHunger + ";\n" +
                        Dictionary.getMessageByKey("Living other animals: ") + StatisticsParameters.otherAlive + ";\n" +
                        Dictionary.getMessageByKey("Total plants: ") + StatisticsParameters.plantAll + ";\n" +
                        Dictionary.getMessageByKey("Eaten plants: ") + StatisticsParameters.plantEaten + ";\n" +
                        Dictionary.getMessageByKey("Living plants: ") + StatisticsParameters.plantAlive + ";\n" +
                        "-------------------------------------------------------------------\n"
        );

        if (SimulationSettings.isDrawAnimalSpecies == true) {
            System.out.println(Dictionary.getMessageByKey("Visualization by animal species:") + "\n");
            drawAnimalSpecies();
            System.out.println("-------------------------------------------------------------------\n");
        }

        if (SimulationSettings.isDrawAllAnimal == true) {
            System.out.println(Dictionary.getMessageByKey("Visualization of all animals on the island:") + "\n");
            drawAllAnimal();
            System.out.println("-------------------------------------------------------------------\n");
        }

    }

    private void drawAllAnimal() {
        int maxSize = 0;
        for (int i = 1; i <= this.land.getLocationsMap().size(); i++) {
            maxSize = Math.max(maxSize, this.land.getLocationsMap().get(i).listObjectsOfLocation.size());
        }

        int maxI = (int) Math.ceil(Math.sqrt(maxSize));

        for (int i = 0; i < this.land.getX(); i++) {
            for (int l = 0; l < maxI; l++) {
                for (int j = 0; j < this.land.getY(); j++) {
                    for (int k = 0; k < maxI; k++) {
                        int index = Pozition.getIdPozitionInMass(maxI, l, k) - 1;
                        List curLocationListObj = this.land.getLocationsMap().get(Pozition.getIdPozitionByXYLand(this.land, i, j)).listObjectsOfLocation;
                        if (curLocationListObj.size() > index)
                            System.out.print(((LocatedOnLocation) curLocationListObj.get(index)).getVisualization());
                        else
                            System.out.print("✖️\uFE0F");
                    }
                    System.out.print("  ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }

    private void drawAnimalSpecies() {
        int maxSize = 0;
        for (int i = 1; i <= this.land.getLocationsMap().size(); i++) {
            maxSize = Math.max(maxSize, this.land.getLocationsMap().get(i).getSetObjOnLoc().size());
        }
        int maxI = (int) Math.ceil(Math.sqrt(maxSize));

        for (int i = 0; i < this.land.getX(); i++) {
            for (int l = 0; l < maxI; l++) {
                for (int j = 0; j < this.land.getY(); j++) {
                    for (int k = 0; k < maxI; k++) {
                        int index = Pozition.getIdPozitionInMass(maxI, l, k) - 1;
                        List<String> list = new ArrayList<>(this.land.getLocationsMap().get(Pozition.getIdPozitionByXYLand(this.land, i, j)).getSetObjOnLoc());
                        if (list.size() > index)
                            System.out.print(list.get(index));
                        else
                            System.out.print("✖️\uFE0F");
                    }
                    System.out.print("  ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }
}
