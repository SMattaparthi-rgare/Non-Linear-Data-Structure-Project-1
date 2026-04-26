package huffman;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanCoding {

    private Map<Character, String> huffmanCodes;

    /*
     * Constructor
     */
    public HuffmanCoding() {
        huffmanCodes = new HashMap<>();
    }

    /*
     * Build Huffman Tree
     */
    public void buildTree(String text) {

        // Step 1: Frequency Count
        Map<Character, Integer> frequencyMap = new HashMap<>();

        for (char ch : text.toCharArray()) {
            frequencyMap.put(ch,
                    frequencyMap.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Priority Queue (Min Heap)
        PriorityQueue<HuffmanNode> pq =
                new PriorityQueue<>(
                        (a, b) -> a.frequency - b.frequency
                );

        for (Map.Entry<Character, Integer> entry :
                frequencyMap.entrySet()) {

            pq.add(
                    new HuffmanNode(
                            entry.getKey(),
                            entry.getValue()
                    )
            );
        }

        // Step 3: Build Tree
        while (pq.size() > 1) {

            HuffmanNode left = pq.poll();
            HuffmanNode right = pq.poll();

            HuffmanNode merged =
                    new HuffmanNode(
                            '-',
                            left.frequency + right.frequency
                    );

            merged.left = left;
            merged.right = right;

            pq.add(merged);
        }

        HuffmanNode root = pq.poll();

        // Step 4: Generate Codes
        generateCodes(root, "");
    }

    /*
     * Recursive Code Generation
     */
    private void generateCodes(HuffmanNode root, String code) {

        if (root == null)
            return;

        // Leaf Node
        if (root.left == null && root.right == null) {
            huffmanCodes.put(root.character, code);
        }

        generateCodes(root.left, code + "0");
        generateCodes(root.right, code + "1");
    }

    /*
     * Display Huffman Codes
     */
    public void displayCodes() {

        System.out.println("=== Huffman Codes ===");

        for (Map.Entry<Character, String> entry :
                huffmanCodes.entrySet()) {

            System.out.println(
                    entry.getKey() + " : " + entry.getValue()
            );
        }
    }

    /*
     * Encode Text
     */
    public String encode(String text) {

        StringBuilder encoded = new StringBuilder();

        for (char ch : text.toCharArray()) {
            encoded.append(huffmanCodes.get(ch));
        }

        return encoded.toString();
    }
    //Generate file
    public void writeCompressedFile(String encodedData) {

    try (FileOutputStream fos =
         new FileOutputStream("src/logs/compressed_logs.huff")) {

        byte[] bytes = encodedData.getBytes();
        fos.write(bytes);

        System.out.println("[INFO] Huffman file created successfully");

    } catch (IOException e) {
        System.out.println("Error writing .huff file: " + e.getMessage());
    }
}

    /*
     * Demo Method
     */
    public void demo() {

        System.out.println("=== Huffman Coding Demo ===");

        String text = "EMERGENCY";

        System.out.println("Original Text: " + text);

        buildTree(text);

        displayCodes();

        String encoded = encode(text);

        System.out.println("Encoded Binary: " + encoded);

         writeCompressedFile(encoded);
    }
}