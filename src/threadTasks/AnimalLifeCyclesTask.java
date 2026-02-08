package threadTasks;

import animals.*;
import island.Land;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;


public class AnimalLifeCyclesTask implements Runnable {
    private Land land;
    private final ExecutorService animalExecutor;
    private List<Future<?>> tasksList = new ArrayList<>();

    private static final Map<Class<? extends Animal>, Double> ANIMAL_SPECIES = new HashMap<>() {{
        put(Bear.class, Math.ceil(Bear.MAX_COUNT_ON_SPACE * 0.1));
        put(Boa.class, Math.ceil(Boa.MAX_COUNT_ON_SPACE * 0.1));
        put(Boar.class, Math.ceil(Boar.MAX_COUNT_ON_SPACE * 0.1));
        put(Buffalo.class, Math.ceil(Buffalo.MAX_COUNT_ON_SPACE * 0.1));
        put(Caterpillar.class, Math.ceil(Caterpillar.MAX_COUNT_ON_SPACE * 0.1));
        put(Deer.class, Math.ceil(Deer.MAX_COUNT_ON_SPACE * 0.1));
        put(Duck.class, Math.ceil(Duck.MAX_COUNT_ON_SPACE * 0.1));
        put(Eagle.class, Math.ceil(Eagle.MAX_COUNT_ON_SPACE * 0.1));
        put(Fox.class, Math.ceil(Fox.MAX_COUNT_ON_SPACE * 0.1));
        put(Goat.class, Math.ceil(Goat.MAX_COUNT_ON_SPACE * 0.1));
        put(Horse.class, Math.ceil(Horse.MAX_COUNT_ON_SPACE * 0.1));
        put(Mouse.class, Math.ceil(Mouse.MAX_COUNT_ON_SPACE * 0.1));
        put(Rabbit.class, Math.ceil(Rabbit.MAX_COUNT_ON_SPACE * 0.1));
        put(Sheep.class, Math.ceil(Sheep.MAX_COUNT_ON_SPACE * 0.1));
        put(Wolf.class, Math.ceil(Wolf.MAX_COUNT_ON_SPACE * 0.1));
    }};

    public AnimalLifeCyclesTask(Land land) {
        this.land = land;

        int cores = Runtime.getRuntime().availableProcessors();
        this.animalExecutor = Executors.newFixedThreadPool(cores * 2);
    }

    @Override
    public void run() {

            List<Animal> animals = new ArrayList<>();

            Map<Integer, List<Animal>> allAliveAnimalsWithLockID = land.getAllAliveAnimalsWithLockID();
            for (List<Animal> animals1 : allAliveAnimalsWithLockID.values()) {
                Double countBear = 0.0, countBoa = 0.0, countBoar = 0.0, countBuffalo = 0.0, countCaterpillar = 0.0, countDeer = 0.0,
                        countDuck = 0.0, countEagle = 0.0, countFox = 0.0, countGoat = 0.0, countHorse = 0.0, countMouse = 0.0,
                        countRabbit = 0.0, countSheep = 0.0, countWolf = 0.0;

                for (Animal animal : animals1) {
                    if (isFull(countBear, countBoa, countBoar, countBuffalo, countCaterpillar, countDeer, countDuck,
                            countEagle, countFox, countGoat, countHorse, countMouse, countRabbit, countSheep, countWolf))
                        break;
                    Double maxCountAnimal = ANIMAL_SPECIES.get(animal.getClass());
                    if (animal instanceof Bear) {
                        if (countBear <= maxCountAnimal) {
                            animals.add(animal);
                            countBear++;
                        }
                    } else if (animal instanceof Boa) {
                        if (countBoa <= maxCountAnimal) {
                            animals.add(animal);
                            countBoa++;
                        }
                    } else if (animal instanceof Boar) {
                        if (countBoar <= maxCountAnimal) {
                            animals.add(animal);
                            countBoar++;
                        }
                    } else if (animal instanceof Buffalo) {
                        if (countBuffalo <= maxCountAnimal) {
                            animals.add(animal);
                            countBuffalo++;
                        }
                    } else if (animal instanceof Caterpillar) {
                        if (countCaterpillar <= maxCountAnimal) {
                            animals.add(animal);
                            countCaterpillar++;
                        }
                    } else if (animal instanceof Deer) {
                        if (countDeer <= maxCountAnimal) {
                            animals.add(animal);
                            countDeer++;
                        }
                    } else if (animal instanceof Duck) {
                        if (countDuck <= maxCountAnimal) {
                            animals.add(animal);
                            countDuck++;
                        }
                    } else if (animal instanceof Eagle) {
                        if (countEagle <= maxCountAnimal) {
                            animals.add(animal);
                            countEagle++;
                        }
                    } else if (animal instanceof Fox) {
                        if (countFox <= maxCountAnimal) {
                            animals.add(animal);
                            countFox++;
                        }
                    } else if (animal instanceof Goat) {
                        if (countGoat <= maxCountAnimal) {
                            animals.add(animal);
                            countGoat++;
                        }
                    } else if (animal instanceof Horse) {
                        if (countHorse <= maxCountAnimal) {
                            animals.add(animal);
                            countHorse++;
                        }
                    } else if (animal instanceof Mouse) {
                        if (countMouse <= maxCountAnimal) {
                            animals.add(animal);
                            countMouse++;
                        }
                    } else if (animal instanceof Rabbit) {
                        if (countRabbit <= maxCountAnimal) {
                            animals.add(animal);
                            countRabbit++;
                        }
                    } else if (animal instanceof Sheep) {
                        if (countSheep <= maxCountAnimal) {
                            animals.add(animal);
                            countSheep++;
                        }
                    } else if (animal instanceof Wolf) {
                        if (countWolf <= maxCountAnimal) {
                            animals.add(animal);
                            countWolf++;
                        }
                    }
                }
            }

            for (Animal animal : animals) {
                Future<?> animalLifeCycleTask = animalExecutor.submit(new OneAnimalLifeCycleTask(animal));
                tasksList.add(animalLifeCycleTask);
            }

    }

    private boolean isFull(Double countBear, Double countBoa, Double countBoar, Double countBuffalo,
                           Double countCaterpillar, Double countDeer, Double countDuck, Double countEagle,
                           Double countFox, Double countGoat, Double countHorse, Double countMouse, Double countRabbit,
                           Double countSheep, Double countWolf) {
        if (countBear == ANIMAL_SPECIES.get(Bear.class) && countBoa == ANIMAL_SPECIES.get(Boa.class) &&
                countBoar == ANIMAL_SPECIES.get(Boar.class) && countBuffalo == ANIMAL_SPECIES.get(Buffalo.class) &&
                countCaterpillar == ANIMAL_SPECIES.get(Caterpillar.class) &&
                countDeer == ANIMAL_SPECIES.get(Deer.class) && countDuck == ANIMAL_SPECIES.get(Duck.class) &&
                countEagle == ANIMAL_SPECIES.get(Eagle.class) && countFox == ANIMAL_SPECIES.get(Fox.class) &&
                countGoat == ANIMAL_SPECIES.get(Goat.class) && countHorse == ANIMAL_SPECIES.get(Horse.class) &&
                countMouse == ANIMAL_SPECIES.get(Mouse.class) && countRabbit == ANIMAL_SPECIES.get(Rabbit.class) &&
                countSheep == ANIMAL_SPECIES.get(Sheep.class) && countWolf == ANIMAL_SPECIES.get(Wolf.class))
            return true;
        return false;
    }

    public void stopSimulation(){
        tasksList.forEach(task->task.cancel(true));
        shutdownExecutors();
    }

    private void shutdownExecutors() {
        this.animalExecutor.shutdown();

        try {
            if (!this.animalExecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                this.animalExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            this.animalExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

}
