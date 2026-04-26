package huffman;

public class HuffmanNode {

    char character;
    int frequency;

    HuffmanNode left;
    HuffmanNode right;

    /*
     * Constructor
     */
    public HuffmanNode(char character, int frequency) {
        this.character = character;
        this.frequency = frequency;
        this.left = null;
        this.right = null;
    }
}