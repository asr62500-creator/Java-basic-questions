import java.io.*;

class Main {

    public static void main(String args[]) {

        String dirname = "C:\\Users\\NSSD1\\OneDrive\\Desktop\\iamithakur._\\3.Third Sem";

        File f1 = new File(dirname);

        if (f1.isDirectory()) {

            System.out.println("Directory of " + dirname);

            String s[] = f1.list();

            if (s != null) {

                for (int i = 0; i < s.length; i++) {

                    File f = new File(f1, s[i]);

                    if (f.isDirectory()) {
                        System.out.println(
                            s[i] + " is a directory"
                        );
                    }
                    else {
                        System.out.println(
                            s[i] + " is a file"
                        );
                    }
                }
            }
        }
        else {
            System.out.println(dirname + " is not a directory");
        }
    }
}