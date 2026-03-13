package huffman;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/**
 * This class contains methods which, when used together, perform the
 * entire Huffman Coding encoding and decoding process
 * 
 * @author Ishaan Ivaturi
 * @author Prince Rawal
 */
public class HuffmanCoding {
    private String fileName;
    private ArrayList<CharFreq> sortedCharFreqList;
    private TreeNode huffmanRoot;
    private String[] encodings;

    /**
     * Constructor used by the driver, sets filename
     * DO NOT EDIT
     * @param f The file we want to encode
     */
    public HuffmanCoding(String f) { 
        fileName = f; 
    }

    /**
     * Reads from filename character by character, and sets sortedCharFreqList
     * to a new ArrayList of CharFreq objects with frequency > 0, sorted by frequency
     */
    public void makeSortedList() {
        StdIn.setFile(fileName);
        String txt = StdIn.readAll();
        char[] charizard = txt.toCharArray();                    // string --> char array
        ArrayList<Character> charList = charToList(charizard);   // char array --> ArrayList<Character>
        Collections.sort(charList);                             // sorts ArrayList

        sortedCharFreqList = new ArrayList<CharFreq>();
        int i = 0;
        while(i < charList.size()){
            char temp = charList.get(i);
            double freq = calculateFreq(charList, temp);
            CharFreq slay = new CharFreq(temp, freq);
            sortedInsert(slay, sortedCharFreqList);
            i = charList.lastIndexOf(temp) + 1; // update
        }
        if (sortedCharFreqList.size() == 1){
            CharFreq fake = new CharFreq();
            char f = (char)((int)(sortedCharFreqList.get(0).getCharacter()) +1);
            fake.setCharacter(f);
            fake.setProbOcc(0);
            sortedInsert(fake, sortedCharFreqList);
        }
    }

    //helper method
    private double calculateFreq(ArrayList<Character> list, char t){        // for sorted list only!!
        double length = list.size();
        if(list.indexOf(t) == -1){
            return 0;
        }
        else{
            int first = list.indexOf(t);
            int last = list.lastIndexOf(t);
            double count = (last-first) + 1;
            double frequency = count/length;
            
            return frequency;
        }
    }

    //helper method
    private void sortedInsert(CharFreq insert, ArrayList<CharFreq> list){
        list.add(insert);
        Collections.sort(list);
    }

    //helper method
    private ArrayList<Character> charToList(char[] charmander) {
        ArrayList<Character> result = new ArrayList<Character>();
        for (char ch : charmander) {
            result.add(ch);
        }
        return result;
    }

    /**
     * Uses sortedCharFreqList to build a huffman coding tree, and stores its root
     * in huffmanRoot
     */
    public void makeTree() {
        Queue<CharFreq> source = new Queue<CharFreq>();
        Queue<TreeNode> target = new Queue<TreeNode>();

        for (CharFreq charmeleon : sortedCharFreqList) {
            source.enqueue(charmeleon);
        }

        while(source.isEmpty() != true){
            TreeNode tortera = new TreeNode();  // our new tree node that will get added to target 
            // target is empty, there's only stuff in source
            if(target.isEmpty() == true){
                // use first CharFreq as left         
                CharFreq temp1 = source.dequeue();
                TreeNode turtwig = new TreeNode();
                turtwig.setData(temp1);

                CharFreq temp2 = new CharFreq();
                TreeNode grotle = new TreeNode();

                if (source.isEmpty() == true){      // this means only one CharFreq in source
                    temp2.setProbOcc(0);
                }
                else{
                    temp2 = source.dequeue();       // else, just get the next one from source
                }
                grotle.setData(temp2);
                
                double newFreq = temp1.getProbOcc() + temp2.getProbOcc();      // newFreg is combo
                CharFreq mimikyu = new CharFreq(null, newFreq);             // new CharFreq has no character

                tortera.setData(mimikyu);   // CharFreq mimikyu 
                tortera.setLeft(turtwig);   // TreeNode turtwig, turtwig.getData() = CharFreq temp1
                tortera.setRight(grotle);   // TreeNode grotle, grotle.getData() = CharFreq temp2
            }
            // first CharFreq prob in target greater than or equal to first CharFreq prob in source
            else if (target.peek().getData().getProbOcc() >= source.peek().getProbOcc()){ //source comes first
                CharFreq temp1 = source.dequeue();
                TreeNode turtwig = new TreeNode();
                turtwig.setData(temp1);
                
                CharFreq temp2 = new CharFreq();
                TreeNode grotle = new TreeNode();

                // last element in source was just dequeued to make temp1
                if (source.isEmpty() == true){
                    temp2 = target.peek().getData(); // first CharFreq from first TreeNode in target
                    grotle = target.dequeue();       // TreeNode grotle = first TreeNode in target
                }
                
                // if they're equal, source still comes first
                else if (target.peek().getData().getProbOcc() >= source.peek().getProbOcc()){
                    temp2 = source.dequeue();
                    grotle.setData(temp2);
                }
                //  target comes before source now
                else if (target.peek().getData().compareTo(source.peek()) < 0){   
                    temp2 = target.peek().getData();
                    grotle = target.dequeue();
                }

                double newFreq = temp1.getProbOcc() + temp2.getProbOcc();
                CharFreq mimikyu = new CharFreq(null, newFreq);

                tortera.setData(mimikyu);
                tortera.setLeft(turtwig);
                tortera.setRight(grotle);
            }
            // first CharFreq prob in target is less than first CharFreq prob in source 
            else if (target.peek().getData().compareTo(source.peek()) < 0){ // target comes first
                CharFreq temp1 = target.peek().getData();
                TreeNode turtwig = target.dequeue();

                CharFreq temp2 = new CharFreq();
                TreeNode grotle = new TreeNode();

                
                // if the only thing in target was just dequeued, take from source
                if (target.isEmpty() == true ){
                    temp2 = source.dequeue();
                    grotle.setData(temp2);
                }
                // if target is less than take from target
                else if (target.peek().getData().getProbOcc() < source.peek().getProbOcc()){   
                    temp2 = target.peek().getData();
                    grotle = target.dequeue();
                }
                // equal or source is less than, take from source
                else {
                    temp2 = source.dequeue();
                    grotle.setData(temp2);
                }

                double newFreq = temp1.getProbOcc() + temp2.getProbOcc();
                CharFreq mimikyu = new CharFreq(null, newFreq);

                tortera.setData(mimikyu);
                tortera.setLeft(turtwig);
                tortera.setRight(grotle);
            }
            target.enqueue(tortera);
        }
        while(target.size() > 1){
            target.enqueue(combine(target.dequeue(), target.dequeue()));
        }
        huffmanRoot = target.peek();
    }

    //helper method
    private TreeNode combine(TreeNode arya, TreeNode marz){
        double combineFreq = arya.getData().getProbOcc() +  marz.getData().getProbOcc();
        CharFreq blank = new CharFreq(null, combineFreq);
        TreeNode combine = new TreeNode();
        combine.setData(blank);
        if(arya.getData().getProbOcc() <= marz.getData().getProbOcc()){
            combine.setLeft(arya);
            combine.setRight(marz);
        }
        else{
            combine.setLeft(marz);
            combine.setRight(arya);
        }
        return combine;
    }

    /**
     * Uses huffmanRoot to create a string array of size 128, where each
     * index in the array contains that ASCII character's bitstring encoding. Characters not
     * present in the huffman coding tree should have their spots in the array left null.
     * Set encodings to this array.
     */
    public void makeEncodings() {
        encodings = new String[128];
        traverse(huffmanRoot, encodings, "");
    }
    
    //helper method
    private void traverse(TreeNode x, String[] arr, String code) {
        if (x == null) {return;}
        traverse(x.getLeft(), arr, code + "0");
        if (x.getData().getCharacter() != null){
            Integer ascii = (int)(x.getData().getCharacter());
            arr[ascii] = code;/*getPathNum(huffmanRoot, x, "");*/
        }
        traverse(x.getRight(), arr, code + "1"); 
    } 
    
    /**
     * Using encodings and filename, this method makes use of the writeBitString method
     * to write the final encoding of 1's and 0's to the encoded file.
     * 
     * @param encodedFile The file name into which the text file is to be encoded
     */
    public void encode(String encodedFile) {
        StdIn.setFile(fileName);
        String bString = new String();
        
        /* Your code goes here */
        while (StdIn.hasNextChar() == true){
            char temp = StdIn.readChar();
            int num = (int)(temp);
            bString += encodings[num];
        }
        writeBitString(encodedFile, bString);
    }
    
    /**
     * Writes a given string of 1's and 0's to the given file byte by byte
     * and NOT as characters of 1 and 0 which take up 8 bits each
     * DO NOT EDIT
     * 
     * @param filename The file to write to (doesn't need to exist yet)
     * @param bitString The string of 1's and 0's to write to the file in bits
     */
    public static void writeBitString(String filename, String bitString) {
        byte[] bytes = new byte[bitString.length() / 8 + 1];
        int bytesIndex = 0, byteIndex = 0, currentByte = 0;

        // Pad the string with initial zeroes and then a one in order to bring
        // its length to a multiple of 8. When reading, the 1 signifies the
        // end of padding.
        int padding = 8 - (bitString.length() % 8);
        String pad = "";
        for (int i = 0; i < padding-1; i++) pad = pad + "0";
        pad = pad + "1";
        bitString = pad + bitString;

        // For every bit, add it to the right spot in the corresponding byte,
        // and store bytes in the array when finished
        for (char c : bitString.toCharArray()) {
            if (c != '1' && c != '0') {
                System.out.println("Invalid characters in bitstring");
                return;
            }

            if (c == '1') currentByte += 1 << (7-byteIndex);
            byteIndex++;
            
            if (byteIndex == 8) {
                bytes[bytesIndex] = (byte) currentByte;
                bytesIndex++;
                currentByte = 0;
                byteIndex = 0;
            }
        }
        
        // Write the array of bytes to the provided file
        try {
            FileOutputStream out = new FileOutputStream(filename);
            out.write(bytes);
            out.close();
        }
        catch(Exception e) {
            System.err.println("Error when writing to file!");
        }
    }

    /**
     * Using a given encoded file name, this method makes use of the readBitString method 
     * to convert the file into a bit string, then decodes the bit string using the 
     * tree, and writes it to a decoded file. 
     * 
     * @param encodedFile The file which has already been encoded by encode()
     * @param decodedFile The name of the new file we want to decode into
     */
    public void decode(String encodedFile, String decodedFile) {
        StdIn.setFile(encodedFile);
        String encoded = readBitString(encodedFile);
        StdOut.setFile(decodedFile);
        TreeNode ptr = huffmanRoot;
        int i = 0;
        while (i < encoded.length()){
            while(ptr != null && ptr.getData().getCharacter() == null){
                /*if (ptr.getLeft() == null && ptr.getRight() == null){
                    //encoded.replace(encoded.charAt(i), ptr.getData().getCharacter());
                    StdOut.print(ptr.getData().getCharacter());
                }
                if (ptr.getRight() == null && ptr.getLeft() != null){
                    ptr = ptr.getLeft();
                }
                if (ptr.getRight() != null && ptr.getLeft() == null){
                    ptr = ptr.getRight();
                }*/
                if (encoded.charAt(i) == '1'){
                    ptr = ptr.getRight();
                }
                else if (encoded.charAt(i) == '0'){
                    ptr = ptr.getLeft();
                }
                i ++;
            }
            StdOut.print(ptr.getData().getCharacter());
            ptr = huffmanRoot; 
        }
        //StdOut.println();
        //StdOut.println(encoded);
	    /* Your code goes here */
    }

    /**
     * Reads a given file byte by byte, and returns a string of 1's and 0's
     * representing the bits in the file
     * DO NOT EDIT
     * 
     * @param filename The encoded file to read from
     * @return String of 1's and 0's representing the bits in the file
     */
    public static String readBitString(String filename) {
        String bitString = "";
        
        try {
            FileInputStream in = new FileInputStream(filename);
            File file = new File(filename);

            byte bytes[] = new byte[(int) file.length()];
            in.read(bytes);
            in.close();
            
            // For each byte read, convert it to a binary string of length 8 and add it
            // to the bit string
            for (byte b : bytes) {
                bitString = bitString + 
                String.format("%8s", Integer.toBinaryString(b & 0xFF)).replace(' ', '0');
            }

            // Detect the first 1 signifying the end of padding, then remove the first few
            // characters, including the 1
            for (int i = 0; i < 8; i++) {
                if (bitString.charAt(i) == '1') return bitString.substring(i+1);
            }
            
            return bitString.substring(8);
        }
        catch(Exception e) {
            System.out.println("Error while reading file!");
            return "";
        }
    }

    /*
     * Getters used by the driver. 
     * DO NOT EDIT or REMOVE
     */

    public String getFileName() { 
        return fileName; 
    }

    public ArrayList<CharFreq> getSortedCharFreqList() { 
        return sortedCharFreqList; 
    }

    public TreeNode getHuffmanRoot() { 
        return huffmanRoot; 
    }

    public String[] getEncodings() { 
        return encodings; 
    }
}
