import java.util.Scanner;
import java.awt.Point; // Used to store character coordinates (row, col)

public class PlayfairCipher {

    // The 5x5 key matrix
    private static char[][] keyTable;
    // Stores the coordinates of each character in the keyTable
    private static Point[] positions;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Get Plaintext Input and Process It
        System.out.print("Enter the plain text: ");
        String plainText = scanner.nextLine();

        // 2. Get Key Input and Process It
        System.out.print("Enter the key: ");
        String key = scanner.nextLine();
        scanner.close();

        // Prepare the key and generate the key table
        key = prepareText(key);
        generateKeyTable(key);

        // Prepare the plaintext for encryption
        String processedPlainText = processPlainText(plainText);
        
        // 3. Encrypt the text
        String cipherText = encrypt(processedPlainText);
        
        // 4. Print results
        System.out.println("\nKey Matrix:");
        printKeyTable();

        System.out.println("\nPlain Text: " + plainText.toLowerCase().replace(" ", ""));
        System.out.println("CipherText: " + cipherText);
    }

    /**
     * Prepares text for key table generation by converting to lowercase,
     * replacing 'j' with 'i', and removing duplicates and non-alphabetic characters.
     */
    private static String prepareText(String text) {
        text = text.toLowerCase().replaceAll("[^a-z]", "");
        text = text.replace("j", "i");
        
        StringBuilder uniqueChars = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (uniqueChars.indexOf(String.valueOf(c)) == -1) {
                uniqueChars.append(c);
            }
        }
        return uniqueChars.toString();
    }

    /**
     * Generates the 5x5 key table.
     */
    private static void generateKeyTable(String key) {
        keyTable = new char[5][5];
        positions = new Point[26];
        String alphabet = "abcdefghiklmnopqrstuvwxyz"; // 'j' is omitted
        String keyWithAlphabet = key + alphabet;

        String uniqueChars = prepareText(keyWithAlphabet);

        int k = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                keyTable[i][j] = uniqueChars.charAt(k);
                // Store the position of the character ('a' = 0, 'b' = 1, ...)
                // 'k' is handled specially as it shares a spot with 'j'
                positions[uniqueChars.charAt(k) - 'a'] = new Point(i, j);
                k++;
            }
        }
    }
    
    /**
     * Processes the plaintext by converting to lowercase, removing spaces,
     * and handling double letters and odd length.
     */
    private static String processPlainText(String text) {
        text = text.toLowerCase().replace(" ", "");
        text = text.replace("j", "i");
        
        // Use the recursive filler method to handle double letters
        text = fillerLetter(text);
        
        // If the length is odd, append 'z' at the end
        if (text.length() % 2 != 0) {
            text += 'z';
        }
        
        return text;
    }
    
    /**
     * Recursively inserts 'x' between identical adjacent letters.
     * This mimics the logic of the original Python `FillerLetter` function.
     */
    private static String fillerLetter(String text) {
        for (int i = 0; i < text.length() - 1; i += 2) {
            if (text.charAt(i) == text.charAt(i + 1)) {
                String newText = text.substring(0, i + 1) + 'x' + text.substring(i + 1);
                return fillerLetter(newText); // Recurse with the modified text
            }
        }
        return text; // Base case: no identical pairs found
    }

    /**
     * Encrypts the prepared plaintext using the generated key table.
     */
    private static String encrypt(String text) {
        StringBuilder cipherText = new StringBuilder();
        
        for (int i = 0; i < text.length(); i += 2) {
            char a = text.charAt(i);
            char b = text.charAt(i + 1);
            
            Point posA = positions[a - 'a'];
            Point posB = positions[b - 'a'];
            
            // Case 1: Same row
            if (posA.x == posB.x) {
                cipherText.append(keyTable[posA.x][(posA.y + 1) % 5]);
                cipherText.append(keyTable[posB.x][(posB.y + 1) % 5]);
            } 
            // Case 2: Same column
            else if (posA.y == posB.y) {
                cipherText.append(keyTable[(posA.x + 1) % 5][posA.y]);
                cipherText.append(keyTable[(posB.x + 1) % 5][posB.y]);
            } 
            // Case 3: Rectangle
            else {
                cipherText.append(keyTable[posA.x][posB.y]);
                cipherText.append(keyTable[posB.x][posA.y]);
            }
        }
        return cipherText.toString();
    }

    /**
     * Prints the 5x5 key table to the console.
     */
    private static void printKeyTable() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(keyTable[i][j] + " ");
            }
            System.out.println();
        }
    }
}