import java.io.*;

class MyConsole {
    public static void main(String s[]) throws IOException {
        Console cs = System.console();
        if (cs == null) {
            System.out.println("No console available");
            return;
        }
        System.out.println("console is available");

        System.out.println("enter the line");
        String s1 = cs.readLine();
        System.out.println(s1);

        System.out.println("Enter the name (5 chars):");
        String s2 = cs.readLine(); // Simplified, removed invalid format
        System.out.println(s2);

        System.out.println("enter the password");
        char[] ch = cs.readPassword();
        if (ch != null) {
            System.out.println(new String(ch));
        }

        System.out.println("Enter the Password (5 chars):");
        char[] ch1 = cs.readPassword();
        if (ch1 != null) {
            System.out.println(new String(ch1));
        }

        Reader r = cs.reader();
        try {
            int x = r.read();
            System.out.println(x);
        } finally {
            r.close();
        }

        PrintWriter pw = cs.writer();
        try {
            pw.println("console via printwriter");
        } finally {
            pw.close();
        }
    }
}