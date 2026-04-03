package fr.fortytwo.avaj.weather;

import fr.fortytwo.avaj.aircraft.Flyable;
import fr.fortytwo.avaj.util.Logger;

import java.util.ArrayList;
import java.util.List;

public class Tower {
    // -List <Flyable*> observers +void registerFlyable* p_flyable)
    // +void registerFlyable* p_flyable)
    // + void unregister(Flyable* p_flyable)
    // #void conditionChanged()
    private List<Flyable> observers = new ArrayList<>();

    public void register(Flyable p_flyable) {
        Logger logger = Logger.getLogger();
        if (!observers.contains(p_flyable)) {
            observers.add(p_flyable);
            logger.log("Tower says: " + p_flyable.identify() + " registered to weather tower.");
        }
    }

    public void unregister(Flyable p_flyable) {
        Logger logger = Logger.getLogger();
        if (observers.contains(p_flyable)) {
            observers.remove(p_flyable);
            logger.log("Tower says: " + p_flyable.identify() + " unregistered from weather tower.");
        }
    }

    public void conditionsChanged() {
        for (int i = observers.size() - 1; i >= 0; i--) {
            observers.get(i).updateConditions();
        }
    }
}