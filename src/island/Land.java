package island;

import animals.*;
import interfaces.LocatedOnLocation;
import plants.Plants;

import java.util.*;

public class Land {
    private final int X;
    private final int Y;
    private Map<Integer, Location> locationsMap = new HashMap<>();

    public Land(int x, int y) {
        this.X = x;
        this.Y = y;
        createLocations();
    }

    private void createLocations() {

        for (int i = 0; i < this.X; i++) {
            for (int j = 0; j < this.Y; j++) {
                Pozition poz = new Pozition(this, i, j);
                locationsMap.put(poz.getIdPozition(), new Location(poz));
            }
        }
    }
    public Map<Integer, Location> getLocationsMap() {
        return locationsMap;
    }


    public int getX() {
        return X;
    }

    public int getY() {
        return Y;
    }

    public Map<Integer, List<Animal>> getAllAliveAnimalsWithLockID() {
        Map<Integer, List<Animal>> animalsInLock = new HashMap<>();

        for (Map.Entry<Integer, Location> enty : this.getLocationsMap().entrySet())
        {
            Integer locId = enty.getKey();
            List<Animal> animals = new ArrayList<>();
            for (LocatedOnLocation animal : enty.getValue().listObjectsOfLocation) {
                if (animal instanceof Animal) {
                    if (((Animal) animal).isAlive())
                    {
                        animals.add((Animal) animal);
                    }
                }
            }
            animalsInLock.put(locId, animals);
        }
        return animalsInLock;
    }

    public class Location {

        private final Pozition pozition;
        private final TypeLocation typeLocation;
        public List<LocatedOnLocation> listObjectsOfLocation = Collections.synchronizedList(new ArrayList<>());

        private Location(Pozition poz) {
            this.pozition = poz;
            this.typeLocation = TypeLocation.NO_TYPE;
        }

        public TypeLocation getTypeLocation() {
            return typeLocation;
        }

        public Pozition getPozition() {
            return pozition;
        }

        @Override
        public int hashCode() {
            return Integer.parseInt(pozition.getPozX().toString() + "" + pozition.getPozY().toString());
        }


        public int getCountPlant() {
            int count = (int) listObjectsOfLocation.stream().filter(a -> a instanceof Plants).count();
            return count;
        }

        public <T> Integer countAnimalsRequestedSpecies(Class<T> clazz) {
            int countAnimalsRequestedSpecies = 0;
            synchronized (listObjectsOfLocation) {
                for (LocatedOnLocation el : listObjectsOfLocation) {
                    if (clazz.isInstance(el)) {
                        countAnimalsRequestedSpecies++;
                    }
                }
            }
            return countAnimalsRequestedSpecies;
        }

        public Set<String> getSetObjOnLoc(){
            Set setObjOnLoc = new HashSet<String>();
            this.listObjectsOfLocation.forEach(el -> setObjOnLoc.add(el.getVisualization()));
            return setObjOnLoc;
        }

    }
}
