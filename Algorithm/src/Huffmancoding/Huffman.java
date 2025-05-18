package Huffmancoding;

import java.util.PriorityQueue;



public class Huffman {

    public static void printCodes(HuffmanNode root, String code) {
        if (root == null) {
            return;
        }
        if (root.left == null && root.right == null) {
            System.out.println(root.ch + ": " + code);
        }
        printCodes(root.left, code + "0");
        printCodes(root.right, code + "1");
    }

    public static int printCodesAndCountBits(HuffmanNode root, String code) {
        if (root == null) {
            return 0;
        }

        if (root.left == null && root.right == null) {
            int bitCount = code.length();
            //System.out.println(root.ch + ": " + code + " (Bits Used: " + bitCount + ")");
            return bitCount;
        }

        int leftBits = printCodesAndCountBits(root.left, code + "0");
        int rightBits = printCodesAndCountBits(root.right, code + "1");

        return leftBits + rightBits;
    }

    public static void main(String[] args) {
        int n = 6;
        int sum1 = n * 8;
        char[] charArray = {'A', 'C', 'E', 'M', 'U', 'Z'};
        int[] charFreq = {100, 53, 133, 60, 44, 8};

        PriorityQueue<HuffmanNode> q = new PriorityQueue<>(n, new HuffmanComparator());
        for (int i = 0; i < n; i++) {
            HuffmanNode hn = new HuffmanNode();
            hn.ch = charArray[i];
            hn.data = charFreq[i];
            hn.left = null;
            hn.right = null;
            q.add(hn);
        }

        while (q.size() > 1) {
            HuffmanNode x = q.poll();
            HuffmanNode y = q.poll();

            HuffmanNode sum = new HuffmanNode();
            sum.data = x.data + y.data;
            sum.ch = '-';
            sum.left = x;
            sum.right = y;

            q.add(sum);
        }
        HuffmanNode root = q.poll();
        int totalBits = printCodesAndCountBits(root, "");
        System.out.println("Before bits:" + sum1);

        double avg = ((double) totalBits / sum1) * 100;

        System.out.println("Total Bits Used: " + totalBits);
        System.out.println("Average: " + avg);
        System.out.println("Huffman Codes:");
        printCodes(root, "");
    }
}
