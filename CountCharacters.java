
import java.io.*;

class CountCharacters {

    public static void main(String args[]) {

        int vowels = 0;
        int digits = 0;
        int spaces = 0;

        try {

            FileReader fr = new FileReader("abc.txt");

            int ch;

            while ((ch = fr.read()) != -1) {

                char c = (char) ch;

                // Count vowels
                if (c == 'a' || c == 'e' || c == 'i' ||
                    c == 'o' || c == 'u' ||
                    c == 'A' || c == 'E' || c == 'I' ||
                    c == 'O' || c == 'U') {

                    vowels++;
                }

                // Count digits
                else if (c >= '0' && c <= '9') {

                    digits++;
                }

                // Count blank spaces
                else if (c == ' ') {

                    spaces++;
                }
            }

            fr.close();

            System.out.println("Number of vowels: " + vowels);
            System.out.println("Number of digits: " + digits);
            System.out.println("Number of blank spaces: " + spaces);

        }
        catch (IOException e) {

            System.out.println("Error: " + e);
        }
    }
}
