// import java.io.IOException;

import java.util.ArrayList;
import java.util.List;

public class Tower {
    // -List <Flyable*> observers +void registerFlyable* p_flyable)
    // +void registerFlyable* p_flyable)
    // + void unregister(Flyable* p_flyable)
    // #void conditionChanged()
    private List<Flyable> observers = new ArrayList<>();

    public void register(Flyable p_flyable) {
        if (!observers.contains(p_flyable)) {
            observers.add(p_flyable);
        }
    }

    public void unregister(Flyable p_flyable) {
        observers.remove(p_flyable);
    }

    // TODO test this more if now it doesnt skip or break anything
    public void conditionsChanged() {
        for (int i = observers.size() - 1; i >= 0; i--) {
            observers.get(i).updateConditions();
        }
    }
}