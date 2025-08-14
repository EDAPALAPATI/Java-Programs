public class Find_Longest_Word_in_Sentence {
    public static void main(String[] args) {
        String sentence = "The quicks brown fox jumps over the lazy dog";
        //split the sentence into words
        String[] sentenceArray=sentence.split(" ");
        // Set the Longest word
        String longestWord = sentenceArray[0];
        for(String word:sentenceArray) {
            if(word.length() > longestWord.length()) {
                longestWord = word; 
            }
        }
        System.out.println("The longest word is: " + longestWord);
    }
}