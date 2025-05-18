package KnapsakProblem;

import java.util.ArrayList;
import java.util.Comparator;

public class KnapsackSolver {

    private int capacity;

    public KnapsackSolver(int capacity) {
        this.capacity = capacity;
    }

    public double getMaxValue(ArrayList<Item> items) {
        items.sort(Comparator.comparingDouble(Item::getRatio).reversed());

        double maxValue = 0;
        int currentWeight = 0;

        for (Item item : items) {
            if (currentWeight >= capacity) {
                break;
            }

            int remaining = capacity - currentWeight;
            double fraction = Math.min(1.0, (double) remaining / item.getWeight());

            maxValue += item.getProfit() * fraction;
            currentWeight += item.getWeight() * fraction;
        }

        return maxValue;
    }
}
