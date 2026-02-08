package threadTasks;

import animals.Animal;

public class OneAnimalLifeCycleTask<T extends Animal> implements Runnable {
    private T animal;

    public OneAnimalLifeCycleTask(T animal) {
        this.animal = animal;
    }

    @Override
    public void run() {
        if (animal.isAlive()) {
            animal.startLifeCycle();
        }
    }

}
