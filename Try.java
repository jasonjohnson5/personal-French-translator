public class Try {
public static String TTF(String sentence) {  /// TTF == Translate To French
        sentence += " "; // Add space to catch the last word
        String word = "";
        String result = "";

        for (int i = 0; i < sentence.length(); i++) {
            char currentChar = sentence.charAt(i);

            if (currentChar != ' ') {
                word += currentChar; // Build the word
            } else {
                // --------------------------------------------------------- french to english
                if (word.equals("hello")) {
                    result += "bonjour";
                } else if (word.equals("world")) {
                    result += "monde";
                } else if (word.equals("yes")) {
                    result += "oui";
                } else if (word.equals("no")) {
                    result += "non";
                } else if (word.equals("please")) {
                    result += "s'il vous plaît";
                } else if (word.equals("thank you")) {
                    result += "merci";
                } else if (word.equals("you")) {
                    result += "vous";
                } else {
                    result += "(?)";                      // result += word; // Unknown word — keep it as is
                }

                result += " "; // Add space after each translated word
                word = "";      // Reset word
            }
        }

        return result.trim();
    }

    public static String TTE (String sentence) {
        sentence += " "; // tje space is tjere for a reason forgetfull fuk.
        String word = "";
        String result = "";

        for (int i = 0; i < sentence.length(); i++) {      //------------------------- english to french
            char currentChar = sentence.charAt(i);

            if (currentChar != ' ') {
                word += currentChar;
            } else {
                if (word.equals("bonjour")) {
                    result += "hello";
                } else if (word.equals("monde")) {
                    result += "world";
                } else if (word.equals("oui")) {
                    result += "yes";
                } else if (word.equals("non")) {
                    result += "no";
                } else if (word.equals("s'il")) {
                    result += "please"; // 
                } else if (word.equals("vous")) {

                } else if (word.equals("plaît")) {
                    
                } else if (word.equals("merci")) {
                    result += "thank you";
                } else {
                    result += "("+ word +  "?)"; /// result += word; // unknown word stays the same
                }

                result += " ";
                word = "";
            }
        }

        return result.trim();
    }

    public static void main(String[] args) {
        String inputF = "hello world please thank donald duck you";
        String outputF = TTF(inputF);
        System.out.println("French: " + outputF);

        String inputE = "bonjour monde s'il vous plaît merci";
        String outputE = TTE(inputE);
        System.out.println("English: " + outputE);
    }
}

// im.