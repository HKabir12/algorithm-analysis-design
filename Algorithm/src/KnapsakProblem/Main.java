package KnapsakProblem;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        
        // int capacity;
        // Scanner scanner = new Scanner(System.in);
        // System.out.println("Enter the Maximum capacity: ");
        // capacity = scanner.nextInt();

        ArrayList<Item> items = new ArrayList<>();
        items.add(new Item("Ob1", 3, 12));
        items.add(new Item("Ob2", 1, 5));
        items.add(new Item("Ob3", 4, 16));
        items.add(new Item("Ob4", 2, 7));
        items.add(new Item("Ob5", 9, 9));
        items.add(new Item("Ob6", 4, 11));
        items.add(new Item("Ob7", 3, 6));

        //int capacity = 15;
        KnapsackSolver knapsack = new KnapsackSolver(15);
        double maxProfit = knapsack.getMaxValue(items);

        System.out.println("Maximum Profit is:\n" + maxProfit);
    }
}