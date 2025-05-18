package KnapsakProblem;

public class Item {

    private String name;
    private int weight;
    private int profit;

    public Item(String name, int weight, int profit) {
        this.name = name;
        this.weight = weight;
        this.profit = profit;
    }

    public String getName() {
        return name;
    }

    public int getWeight() {
        return weight;
    }

    public int getProfit() {
        return profit;
    }

    public double getRatio() {
        return (double) profit / weight;
    }
}