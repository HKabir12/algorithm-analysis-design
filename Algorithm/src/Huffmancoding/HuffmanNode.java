package Huffmancoding;

import java.util.Comparator;

class HuffmanNode {
    char ch;
    int data;
    HuffmanNode left, right;
}

// Comparator for PriorityQueue
class HuffmanComparator implements Comparator<HuffmanNode> {
    public int compare(HuffmanNode a, HuffmanNode b) {
        return a.data - b.data; // Min-heap (ascending order)
    }
}