import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.net.*;
import java.io.*;
import java.text.*;

public class NetDemo extends Panel implements KeyListener {
    static Frame myFrame;
    TextField tf;
    TextArea ta;
    Panel p1, p2, p3;
    Scrollbar sb1, sb2;
    String currentPath = System.getProperty("user.dir");
    String prompt = ">", Temp = "", drive_Name = "";
    int commandNum = 0, tempCommand = 0;
    Object val;
    ArrayList ll = new ArrayList();
    String currentContent = "", path = "";
    boolean edition;
    boolean editOn = false; // Added missing variable

    public NetDemo() {
        ta = new TextArea(25, 75);
        tf = new TextField(75);
        p1 = new Panel();
        p1.setBackground(Color.lightGray);
        p2 = new Panel();
        p2.setBackground(Color.lightGray);

        setLayout(new BorderLayout());
        p1.add(ta, BorderLayout.NORTH);
        add(p1, BorderLayout.NORTH);
        p2.add(tf, BorderLayout.NORTH);
        add(p2, BorderLayout.SOUTH);

        Font f = new Font("Monospaced", Font.PLAIN, 15);
        ta.setFont(f);
        tf.setFont(f);

        ta.setBackground(Color.white);
        ta.setForeground(Color.black);
        tf.setBackground(Color.white);
        tf.setForeground(Color.black);

        ta.append("Title:    Molecule Virtual OS\n");
        ta.append(currentPath + prompt);
        ta.setEditable(false);

        tf.addKeyListener(this);
        requestFocus();
        tf.requestFocus();
    }

    void p(String s) { ta.append(s); }

    public void keyPressed(KeyEvent ke) {
        commandControl(ke);
    }

    public void keyReleased(KeyEvent ke) {}
    public void keyTyped(KeyEvent ke) {}

    protected void commandControl(KeyEvent ke) {
        edition = false;
        char c = ke.getKeyChar();
        int key = ke.getKeyCode();

        if (key == KeyEvent.VK_UP) {
            tempCommand = tempCommand - 1;
            try {
                val = ll.get(tempCommand);
                String commandSel = (String)val;
                tf.setText("");
                tf.setText(commandSel);
            } catch(Exception e) {}
        }

        if (key == KeyEvent.VK_DOWN) {
            tempCommand = tempCommand + 1;
            try {
                val = ll.get(tempCommand);
                String commandSel = (String)val;
                tf.setText("");
                tf.setText(commandSel);
            } catch(Exception e) {}
        }

        if (c == '\n') {
            String ta_Address = "", command = "";
            String commandEnter = tf.getText();
            commandEnter = commandEnter.trim();
            int i, commandMode;

            if (!commandEnter.equals("")) {
                ll.add(commandEnter);
                commandNum = commandNum + 1;
                tempCommand = commandNum;

                try {
                    String tmp1 = currentPath + "/" + commandEnter;
                    String tmp2 = tmp1.replace('\\', '/');
                    StringTokenizer st1 = new StringTokenizer(tmp2);
                    String tmp3 = st1.nextToken();
                    String tmp4 = st1.nextToken();
                    tmp2 = tmp3 + tmp4;
                } catch(Exception e) {}

                tf.setText("");
                StringTokenizer tokenizer = new StringTokenizer(commandEnter);

                // EXIT COMMAND
                if (commandEnter.equals("exit")) {
                    ta.setText(currentContent);
                    ta.setEditable(false);
                    tf.setText("");
                    editOn = false;
                    ta.append(currentPath + prompt);
                    myFrame.setTitle("Molecule (NetDemo Console) - Type 'help' or '?' for Help");
                }
                // SAVE COMMAND
                else if (commandEnter.startsWith("save") || commandEnter.startsWith("save ")) {
                    String token = tokenizer.nextToken();
                    String taContent = ta.getText();
                    char opchar;
                    int count, countLimit = taContent.length();

                    while(tokenizer.hasMoreTokens()) {
                        try {
                            token = tokenizer.nextToken();
                            FileOutputStream fout = new FileOutputStream(drive_Name + currentPath + "/" + token);

                            for (count = 0; count < countLimit; count++) {
                                opchar = taContent.charAt(count);
                                fout.write((int)opchar);
                            }
                            fout.close();
                        } catch(Exception e) {
                            ta.append("Error: Can't save program '" + token + "'\n");
                        }
                    }
                    tf.setText("");
                    tf.requestFocus();
                }
                // IP COMMAND
                else if (commandEnter.startsWith("ip") || commandEnter.startsWith("ip ")) {
                    int ServerError = 0;
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    ta.setEditable(false);
                    String token = tokenizer.nextToken();

                    while(tokenizer.hasMoreTokens()) {
                        token = tokenizer.nextToken();
                        try {
                            InetAddress SW[] = InetAddress.getAllByName(token);
                            for(i = 0; i < SW.length; i++)
                                ta_Address = ta_Address + SW[i] + "\n";
                            ta.setEditable(true);
                            ta.append(ta_Address + "\n");
                            ta.setEditable(false);
                        } catch(Exception e) {
                            ServerError = 1;
                            String cannotFindServer = token;
                            ta.append("Error: Can't find server '" + cannotFindServer + "'\n");
                        }
                    }
                    if (ServerError == 1) {
                        ta.append(currentPath + prompt);
                        tf.requestFocus();
                    }
                }
                // URLINFO COMMAND
                else if (commandEnter.startsWith("urlinfo") || commandEnter.startsWith("urlinfo ")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    ta.setEditable(false);
                    String token = tokenizer.nextToken();

                    while(tokenizer.hasMoreTokens()) {
                        token = tokenizer.nextToken();
                        try {
                            URL hp = new URL(token);
                            URLConnection hpCon = hp.openConnection();
                            ta.append("'" + token + "' available data: \n");
                            ta.append("Date: " + new Date(hpCon.getDate()) + "\n");
                            ta.append("Content/Type: " + hpCon.getContentType() + "\n");
                            ta.append("Last Modified: " + new Date(hpCon.getLastModified()) + "\n");
                            ta.append(ta_Address + "\n\n");
                        } catch(Exception e) {
                            String cannotFindServer = token;
                            ta.append("Error: Can't find server '" + cannotFindServer + "'\n");
                            ta.append("Usage: urlinfo http://" + cannotFindServer + "\n");
                        }
                    }
                    ta.append(currentPath + prompt);
                    tf.requestFocus();
                }
                // RUN COMMAND
                else if (commandEnter.startsWith("run") || commandEnter.startsWith("run ")) {
                    int runError = 0;
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    ta.setEditable(false);
                    String token = tokenizer.nextToken();
                    String ta_Run = "";

                    while(tokenizer.hasMoreTokens()) {
                        token = tokenizer.nextToken();
                        Runtime r = Runtime.getRuntime();
                        Process p = null;
                        try {
                            p = r.exec(token);
                            ta_Run = ta_Run + token + "\n";
                        } catch(Exception e) {
                            String cannotRunFile = token;
                            ta.append("Error: Can't run program '" + cannotRunFile + "'\n");
                        }
                    }
                    ta.append("The file(s) started are:\n" + ta_Run + "\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // WHOIS COMMAND
                else if (commandEnter.startsWith("whois ") || commandEnter.startsWith("whois")) {
                    int whois = 0, ch;
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    ta.setEditable(false);
                    String token = tokenizer.nextToken();
                    String ta_Whois = "", Whois = "";

                    while(tokenizer.hasMoreTokens()) {
                        token = tokenizer.nextToken();
                        try {
                            Socket s = new Socket("internic.net", 43);
                            InputStream in = s.getInputStream();
                            OutputStream out = s.getOutputStream();
                            Whois = token + "\n";
                            byte buf[] = Whois.getBytes();
                            out.write(buf);
                            while ((ch = in.read()) != -1) {
                                ta_Whois = ta_Whois + (char)ch;
                            }
                            ta.append(ta_Whois);
                            s.close();
                        } catch(Exception e) {
                            String cannotFindWhois = token;
                            ta.append("Error: Can't find server '" + cannotFindWhois + "'\n");
                        }
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // FIND COMMAND
                else if (commandEnter.startsWith("find ") || commandEnter.startsWith("find")) {
                    boolean findFile;
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    String token = tokenizer.nextToken();
                    String ta_FileExists = "", ta_FileDoesNotExist = "";

                    while(tokenizer.hasMoreTokens()) {
                        token = tokenizer.nextToken();
                        try {
                            File isHere = new File(token);
                            findFile = isHere.exists();

                            if (findFile == true) {
                                ta_FileExists = ta_FileExists + token + "\n";
                            } else {
                                ta_FileDoesNotExist = ta_FileDoesNotExist + token + "\n";
                            }
                        } catch(Exception e) {
                            ta.append("Error: Can't execute command 'find'\n");
                        }
                    }
                    ta.append("The file(s) exist(s):\n");
                    ta.append(ta_FileExists);
                    ta.append("The file(s) do(es) not exist(s):\n");
                    ta.append(ta_FileDoesNotExist + "\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // BLACK VIDEO (BV) COMMAND
                else if (commandEnter.equalsIgnoreCase("bv")) {
                    ta.setBackground(Color.black);
                    tf.setBackground(Color.black);
                    ta.setForeground(Color.lightGray);
                    tf.setForeground(Color.lightGray);
                }
                // DIR COMMAND
                else if (commandEnter.equalsIgnoreCase("dir")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    int j = 0;
                    try {
                        File dir = new File(drive_Name + currentPath);
                        ta.append("\nFiles\n---\n");
                        String[] fileNames = dir.list();

                        for (j = 0; j < fileNames.length; j++) {
                            File f = new File(fileNames[j]);
                            ta.append(fileNames[j] + "\n");
                        }
                        ta.append("\nTotal Files: " + j + "\n");
                    } catch(Exception e) {
                        ta.append("Error listing directory\n");
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // CLS COMMAND
                else if (commandEnter.equalsIgnoreCase("cls")) {
                    ta.setText("");
                    ta.append(currentPath + prompt);
                    tf.requestFocus();
                }
                // GREEN VIDEO (GV) COMMAND
                else if (commandEnter.equalsIgnoreCase("gv")) {
                    ta.setBackground(Color.black);
                    tf.setBackground(Color.black);
                    ta.setForeground(Color.green);
                    tf.setForeground(Color.green);
                }
                // DATE COMMAND
                else if (commandEnter.equalsIgnoreCase("date")) {
                    Date date = new Date();
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    ta.append("Current date: " + date + "\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                    tf.requestFocus();
                }
                // CD COMMAND
                else if (commandEnter.startsWith("cd ")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    try {
                        String token = tokenizer.nextToken();
                        token = tokenizer.nextToken();
                        File cd = new File(drive_Name + currentPath + "/" + token);
                        path = drive_Name + currentPath + "/" + token;
                        if (cd.exists()) {
                            currentPath = path;
                        } else {
                            ta.append("Error: Directory doesn't exist\n");
                        }
                    } catch(Exception e) {
                        ta.append("Error: Can't execute command 'cd'\n");
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                    tf.requestFocus();
                }
                // SHOW COMMAND
                else if (commandEnter.startsWith("show ") || commandEnter.startsWith("show")) {
                    int ic;
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    String token = tokenizer.nextToken();
                    String fileContent = "";

                    while(tokenizer.hasMoreTokens()) {
                        token = tokenizer.nextToken();
                        try {
                            FileInputStream fin = new FileInputStream(drive_Name + currentPath + "/" + token);
                            do {
                                ic = fin.read();
                                if (ic != -1) fileContent = fileContent + (char)ic;
                            } while(ic != -1);
                            fin.close();
                            ta.append(fileContent);
                        } catch(Exception e) {
                            String cannotShowFile = token;
                            ta.append("Error: Can't show file '" + cannotShowFile + "'\n");
                        }
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // COPY COMMAND
                else if (commandEnter.startsWith("copy ") || commandEnter.startsWith("copy")) {
                    int ic;
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    FileInputStream fin;
                    FileOutputStream fout;

                    try {
                        String token = tokenizer.nextToken();
                        token = tokenizer.nextToken();
                        fin = new FileInputStream(drive_Name + currentPath + "/" + token);
                        token = tokenizer.nextToken();
                        fout = new FileOutputStream(drive_Name + currentPath + "/" + token);

                        do {
                            ic = fin.read();
                            if (ic != -1) fout.write(ic);
                        } while(ic != -1);
                        fin.close();
                        fout.close();
                    } catch(Exception e) {
                        ta.append("Error: Can't execute 'copy' command\n");
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // RENAME COMMAND
                else if (commandEnter.startsWith("ren ") || commandEnter.startsWith("ren")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    try {
                        String token = tokenizer.nextToken();
                        token = tokenizer.nextToken();
                        File oldFile = new File(drive_Name + currentPath + "/" + token);
                        if (!oldFile.exists()) {
                            ta.append("Error: File '" + oldFile + "' doesn't exist\n");
                        } else {
                            token = tokenizer.nextToken();
                            File newFile = new File(drive_Name + currentPath + "/" + token);
                            oldFile.renameTo(newFile);
                        }
                    } catch(Exception e) {
                        ta.append("Error: Can't execute 'ren' command\n");
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // KILL (DELETE) COMMAND
                else if (commandEnter.startsWith("kill ") || commandEnter.startsWith("kill")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    String token = tokenizer.nextToken();

                    while(tokenizer.hasMoreTokens()) {
                        try {
                            token = tokenizer.nextToken();
                            File killFile = new File(drive_Name + currentPath + "/" + token);
                            if (!killFile.exists()) {
                                ta.append("Error: File '" + killFile + "' doesn't exist\n");
                            } else {
                                killFile.delete();
                            }
                        } catch(Exception e) {
                            ta.append("Error: Can't execute 'kill' command\n");
                        }
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // MD (MAKE DIRECTORY) COMMAND
                else if (commandEnter.startsWith("md ") || commandEnter.startsWith("md")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    while(tokenizer.hasMoreTokens()) {
                        try {
                            String token = tokenizer.nextToken();
                            token = tokenizer.nextToken();
                            File md = new File(drive_Name + currentPath + "/" + token);
                            md.mkdir();
                        } catch(Exception e) {
                            ta.append("Error: Can't execute 'md' command\n");
                        }
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // EDIT COMMAND
                else if (commandEnter.startsWith("edit ") || commandEnter.startsWith("edit")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    currentContent = ta.getText();
                    int ic;
                    String fileContent = "", currentFile = "";
                    String token = tokenizer.nextToken();
                    ta.setText("");
                    try {
                        token = tokenizer.nextToken();
                        currentFile = token;
                        FileInputStream fin = new FileInputStream(drive_Name + currentPath + "/" + token);
                        do {
                            ic = fin.read();
                            if (ic != -1) fileContent = fileContent + (char)ic;
                        } while (ic != -1);
                        fin.close();
                        ta.append(fileContent);
                        editOn = true;
                        myFrame.setTitle("NetDemo Console - Edit Mode (Type 'exit' to quit) - " + currentFile);
                    } catch(Exception e) {
                        ta.setText("");
                        editOn = true;
                        myFrame.setTitle("NetDemo Console - Edit Mode (Type 'exit' to quit)");
                        ta.requestFocus();
                    }
                }
                // LOCAL COMMAND
                else if (commandEnter.startsWith("local ") || commandEnter.startsWith("local")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    String token = tokenizer.nextToken();
                    Date date = new Date();
                    DateFormat df;
                    Locale country = Locale.US;

                    try {
                        token = tokenizer.nextToken();
                        if (token.equals("-us")) {
                            ta.append("United States: \n");
                            country = Locale.US;
                        }
                        if (token.equals("-uk")) {
                            ta.append("United Kingdom: \n");
                            country = Locale.UK;
                        }
                        if (token.equals("-jp")) {
                            ta.append("Japan: \n");
                            country = Locale.JAPAN;
                        }
                        if (token.equals("-kr")) {
                            ta.append("Korea: \n");
                            country = Locale.KOREA;
                        }
                        if (token.equals("-fr")) {
                            ta.append("France: \n");
                            country = Locale.FRANCE;
                        }
                        if (token.equals("-gr")) {
                            ta.append("Germany: \n");
                            country = Locale.GERMANY;
                        }
                        if (token.equals("-it")) {
                            ta.append("Italy: \n");
                            country = Locale.ITALY;
                        }
                        if (token.equals("-ca")) {
                            ta.append("Canada: \n");
                            country = Locale.CANADA;
                        }
                        if (token.equals("-ch")) {
                            ta.append("China: \n");
                            country = Locale.CHINA;
                        }
                        if (token.equals("-tw")) {
                            ta.append("Taiwan: \n");
                            country = Locale.TAIWAN;
                        }
                        df = DateFormat.getDateTimeInstance(DateFormat.FULL, DateFormat.FULL, country);
                        ta.append(df.format(date) + "\n");
                    } catch(Exception e) {
                        ta.append("Error: Invalid locale specification\n");
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // SORT COMMAND
                else if (commandEnter.startsWith("sort ") || commandEnter.startsWith("sort")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    String token = tokenizer.nextToken();
                    TreeSet ts = new TreeSet();

                    while(tokenizer.hasMoreTokens()) {
                        token = tokenizer.nextToken();
                        try {
                            ts.add(token);
                        } catch(Exception e) {
                            ta.append("Error: Can't execute command 'sort'\n");
                        }
                    }
                    ta.append("The sorted list:\n");
                    ta.append(ts + "\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // MEMCHECK COMMAND
                else if (commandEnter.equalsIgnoreCase("memcheck")) {
                    Runtime r = Runtime.getRuntime();
                    long mem1;
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    ta.append("Total Memory: " + r.totalMemory() + " bytes\n");
                    ta.append("Initial free Memory: " + r.freeMemory() + " bytes\n");
                    r.gc();
                    mem1 = r.freeMemory();
                    ta.append("Free memory after Garbage collection: " + mem1 + " bytes\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // OSINFO COMMAND
                else if (commandEnter.equalsIgnoreCase("osinfo")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    String os_arch = System.getProperty("os.arch");
                    String os_name = System.getProperty("os.name");
                    String os_version = System.getProperty("os.version");
                    String usr_Name = System.getProperty("user.name");
                    String usr_Home = System.getProperty("user.home");

                    ta.append("OS Architecture: " + os_arch + " type\n");
                    ta.append("OS Name: " + os_name);
                    if (os_name.equals("Windows 95")) ta.append(" (Windows 98/ME)\n");
                    else ta.append("\n");
                    ta.append("OS Version: " + os_version + "\n");
                    ta.append("User Name: " + usr_Name + "\n");
                    ta.append("User Home: " + usr_Home + "\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // HELP COMMAND
                else if (commandEnter.equalsIgnoreCase("help") || commandEnter.equals("?")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    ta.append("----------------------------------------\n");
                    ta.append(" COMMAND | MEANING | EXAMPLE\n");
                    ta.append("----------------------------------------\n");
                    ta.append(" ip     | Information Protocol | ip google.com\n");
                    ta.append(" urlinfo| URL Information | urlinfo http://example.com\n");
                    ta.append(" run    | Run program | run program.exe\n");
                    ta.append(" whois  | WHOIS lookup | whois example.com\n");
                    ta.append(" find   | Find files | find *.txt\n");
                    ta.append(" bv     | Black Video | bv\n");
                    ta.append(" gv     | Green Video | gv\n");
                    ta.append(" ren    | Rename files | ren old.txt new.txt\n");
                    ta.append(" md     | Create directory | md newdir\n");
                    ta.append(" show   | Show file content | show readme.txt\n");
                    ta.append(" osinfo | OS Information | osinfo\n");
                    ta.append(" exit   | Exit edit mode | exit\n");
                    ta.append(" help   | Show help | help\n");
                    ta.append(" ?      | Show help | ?\n");
                    ta.append(" quit   | Quit program | quit\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                    tf.requestFocus();
                }
                // QUIT COMMAND
                else if (commandEnter.equalsIgnoreCase("quit")) {
                    System.exit(0);
                }
                // UNKNOWN COMMAND
                else {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    try {
                        Runtime r = Runtime.getRuntime();
                        Process p = r.exec(commandEnter);
                    } catch(Exception e) {
                        ta.append("Error: Illegal command call\n");
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                    tf.requestFocus();
                }
            }
        }
    }

    public static void main(String args[]) {
        myFrame = new Frame("Molecule (NetDemo Console) - Type 'help' or '?' for Help");
        NetDemo nd = new NetDemo();
        myFrame.add(nd);
        myFrame.setSize(600, 400);
        myFrame.setLocation(200, 100);
        myFrame.pack();
        myFrame.setResizable(false);
        myFrame.setVisible(true);

        myFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }
}