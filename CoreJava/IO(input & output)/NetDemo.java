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
    ArrayList<String> ll = new ArrayList<String>();
    String currentContent = "", path = "", currentFile = "";
    boolean edition = false, editOn = false;

    public NetDemo() {
        ta = new TextArea(30, 100); // Increased rows and columns for better visibility
        tf = new TextField(50);

        ta.setBackground(Color.white);
        ta.setForeground(Color.black);
        tf.setBackground(Color.white);
        tf.setForeground(Color.black);

        ta.append("Title:    Molecule Virtual OS\n");
        ta.append(currentPath + prompt);
        ta.setEditable(false);

        tf.addKeyListener(this);
        tf.requestFocus();
    }

    void p(String s) { ta.append(s); }

    protected void commandControl(KeyEvent ke) {
        char c = ke.getKeyChar();
        int key = ke.getKeyCode();

        if (key == KeyEvent.VK_UP) {
            tempCommand--;
            if (tempCommand < 0) tempCommand = 0;
            try {
                val = ll.get(tempCommand);
                String commandSel = (String) val;
                tf.setText(commandSel);
            } catch (Exception e) {}
        }

        if (key == KeyEvent.VK_DOWN) {
            tempCommand++;
            if (tempCommand >= ll.size()) tempCommand = ll.size() - 1;
            try {
                val = ll.get(tempCommand);
                String commandSel = (String) val;
                tf.setText(commandSel);
            } catch (Exception e) {}
        }

        if (c == '\n') {
            String commandEnter = tf.getText().trim();

            if (!commandEnter.isEmpty()) {
                ll.add(commandEnter);
                commandNum++;
                tempCommand++;

                tf.setText("");
                StringTokenizer tokenizer = new StringTokenizer(commandEnter);

                // HELP COMMAND
                if (commandEnter.equalsIgnoreCase("help") || commandEnter.equalsIgnoreCase("?")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    ta.append("--------------------------------------------------\n");
                    ta.append("COMMAND | MEANING                  | EXAMPLE\n");
                    ta.append("--------------------------------------------------\n");
                    ta.append("ip       | Internet Protocol       | ip yahoo.com hotmail.com\n");
                    ta.append("run      | Run Program             | run calc notepad word prog\n");
                    ta.append("date     | Shows Date              | date\n");
                    ta.append("cls      | Clears Screen           | cls\n");
                    ta.append("cd       | Changes directory       | cd Programs\n");
                    ta.append("copy     | Copy files              | copy readme.txt\n");
                    ta.append("dir      | Shows Directory         | dir\n");
                    ta.append("memcheck | Checks Memory           | memcheck\n");
                    ta.append("prompt   | Changes Prompt sign     | prompt >>\n");
                    ta.append("urlinfo  | Gives URL information   | urlinfo http://www.yahoo.com\n");
                    ta.append("sort     | Sorts given data        | sort bad perfect great\n");
                    ta.append("edit     | Goes to Edit mode       | edit filename(optional)\n");
                    ta.append("find     | Finds file              | find prog.dbm hello.txt\n");
                    ta.append("kill     | Deletes file            | kill file1.txt file2.txt\n");
                    ta.append("save     | Saves file in edit mode | save file1 file2 file3\n");
                    ta.append("local    | Shows country Time & Date | local\n");
                    ta.append("nv       | Normal Video            | nv\n");
                    ta.append("bv       | Black Video             | bv\n");
                    ta.append("gv       | Green Video             | gv\n");
                    ta.append("ov       | Orange Video            | ov\n");
                    ta.append("yv       | Yellow Video            | yv\n");
                    ta.append("ren      | Rename files            | ren oldName.txt newName.txt\n");
                    ta.append("md       | Creates new Directory   | md newDirectory\n");
                    ta.append("show     | Shows file content      | show readme.txt\n");
                    ta.append("osinfo   | OS Information          | osinfo\n");
                    ta.append("exit     | Exits from Edit Mode    | exit\n");
                    ta.append("whois    | Gives site information  | whois internic.net\n");
                    ta.append("quit     | Quits NetDemo           | quit\n");
                    ta.append("--------------------------------------------------\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // IP COMMAND
                else if (commandEnter.startsWith("ip")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    while (tokenizer.hasMoreTokens()) {
                        String token = tokenizer.nextToken();
                        try {
                            InetAddress[] addresses = InetAddress.getAllByName(token);
                            for (InetAddress addr : addresses) {
                                ta.append(addr.getHostAddress() + "\n");
                            }
                        } catch (Exception e) {
                            ta.append("Error: Can't find server '" + token + "'\n");
                        }
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // URLINFO COMMAND
                else if (commandEnter.startsWith("urlinfo")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    while (tokenizer.hasMoreTokens()) {
                        String token = tokenizer.nextToken();
                        try {
                            URL hp = new URL(token);
                            URLConnection hpCon = hp.openConnection();
                            ta.append("'" + token + "' available data:\n");
                            ta.append("Date: " + new Date(hpCon.getDate()) + "\n");
                            ta.append("Content/Type: " + hpCon.getContentType() + "\n");
                            ta.append("Last Modified: " + new Date(hpCon.getLastModified()) + "\n");
                        } catch (Exception e) {
                            ta.append("Error: Can't find server '" + token + "'\n");
                            ta.append("Usage: urlinfo http://" + token + "\n");
                        }
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // EXIT COMMAND
                else if (commandEnter.equalsIgnoreCase("exit")) {
                    ta.setText(currentContent);
                    ta.setEditable(false);
                    editOn = false;
                    ta.append(currentPath + prompt);
                    myFrame.setTitle("Molecule (NetDemo Console) - Type 'help' or '?' for Help");
                }
                // SAVE COMMAND
                else if (commandEnter.startsWith("save")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    String taContent = ta.getText();
                    while (tokenizer.hasMoreTokens()) {
                        String token = tokenizer.nextToken();
                        try {
                            FileOutputStream fout = new FileOutputStream(drive_Name + currentPath + "/" + token);
                            byte[] bytes = taContent.getBytes();
                            fout.write(bytes);
                            fout.close();
                        } catch (Exception e) {
                            ta.append("Error: Can't save program '" + token + "'\n");
                        }
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // RUN COMMAND
                else if (commandEnter.startsWith("run")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    StringBuilder taRun = new StringBuilder();
                    while (tokenizer.hasMoreTokens()) {
                        String token = tokenizer.nextToken();
                        try {
                            Runtime.getRuntime().exec(token);
                            taRun.append(token).append("\n");
                        } catch (Exception e) {
                            ta.append("Error: Can't run program '" + token + "'\n");
                        }
                    }
                    ta.append("The file(s) started are:\n" + taRun.toString() + "\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // FIND COMMAND
                else if (commandEnter.startsWith("find")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    StringBuilder exists = new StringBuilder(), notExists = new StringBuilder();
                    while (tokenizer.hasMoreTokens()) {
                        String token = tokenizer.nextToken();
                        File file = new File(drive_Name + currentPath + "/" + token);
                        if (file.exists()) exists.append(token).append("\n");
                        else notExists.append(token).append("\n");
                    }
                    ta.append("The file(s) exist(s):\n").append(exists).append("The file(s) do(es) not exist(s):\n").append(notExists).append("\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // DISPLAY MODE COMMANDS
                else if (commandEnter.equalsIgnoreCase("bv")) { // Black Video
                    ta.setBackground(Color.black);
                    tf.setBackground(Color.black);
                    ta.setForeground(Color.lightGray);
                    tf.setForeground(Color.lightGray);
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                } else if (commandEnter.equalsIgnoreCase("nv")) { // Normal Video
                    ta.setBackground(Color.white);
                    tf.setBackground(Color.white);
                    ta.setForeground(Color.black);
                    tf.setForeground(Color.black);
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                } else if (commandEnter.equalsIgnoreCase("ov")) { // Orange Video
                    ta.setBackground(Color.black);
                    tf.setBackground(Color.black);
                    ta.setForeground(Color.orange);
                    tf.setForeground(Color.orange);
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                } else if (commandEnter.equalsIgnoreCase("yv")) { // Yellow Video
                    ta.setBackground(Color.black);
                    tf.setBackground(Color.black);
                    ta.setForeground(Color.yellow);
                    tf.setForeground(Color.yellow);
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                } else if (commandEnter.equalsIgnoreCase("gv")) { // Green Video
                    ta.setBackground(Color.black);
                    tf.setBackground(Color.black);
                    ta.setForeground(Color.green);
                    tf.setForeground(Color.green);
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // DATE COMMAND
                else if (commandEnter.equalsIgnoreCase("date")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    ta.append("Current date: " + new Date() + "\n\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // CLEAR SCREEN COMMAND
                else if (commandEnter.equalsIgnoreCase("cls")) {
                    ta.setText(currentPath + prompt);
                }
                // DIRECTORY COMMANDS
                else if (commandEnter.equalsIgnoreCase("dir")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    File dir = new File(drive_Name + currentPath);
                    ta.append("\nFiles\n---\n");
                    String[] fileNames = dir.list();
                    if (fileNames != null) {
                        for (String fileName : fileNames) {
                            File f = new File(fileName);
                            ta.append(fileName + "\n");
                        }
                    }
                    ta.append("\nTotal Files: " + (fileNames != null ? fileNames.length : 0));
                    ta.append("\n\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                } else if (commandEnter.startsWith("cd ")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    try {
                        String token = tokenizer.nextToken();
                        File cd = new File(drive_Name + currentPath + "/" + token);
                        if (cd.exists() && cd.isDirectory()) currentPath = drive_Name + currentPath + "/" + token;
                        else ta.append("Error: Directory doesn't exist\n");
                    } catch (Exception e) {
                        ta.append("Error: Can't execute command 'cd'\n");
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                } else if (commandEnter.equalsIgnoreCase("cd..")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    try {
                        File dir = new File(currentPath);
                        currentPath = dir.getParent() != null ? dir.getParent() : currentPath;
                    } catch (Exception e) {
                        ta.append("Error: Can't execute command 'cd'\n");
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // SHOW FILE COMMAND
                else if (commandEnter.startsWith("show")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    while (tokenizer.hasMoreTokens()) {
                        String token = tokenizer.nextToken();
                        try {
                            FileInputStream fin = new FileInputStream(drive_Name + currentPath + "/" + token);
                            byte[] buffer = new byte[fin.available()];
                            fin.read(buffer);
                            ta.append(new String(buffer) + "\n");
                            fin.close();
                        } catch (Exception e) {
                            ta.append("Error: Can't show file '" + token + "'\n");
                        }
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // COPY FILE COMMAND
                else if (commandEnter.startsWith("copy")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    try {
                        String source = tokenizer.nextToken();
                        String dest = tokenizer.nextToken();
                        FileInputStream fin = new FileInputStream(drive_Name + currentPath + "/" + source);
                        FileOutputStream fout = new FileOutputStream(drive_Name + currentPath + "/" + dest);
                        byte[] buffer = new byte[fin.available()];
                        fin.read(buffer);
                        fout.write(buffer);
                        fin.close();
                        fout.close();
                    } catch (Exception e) {
                        ta.append("Error: Can't execute 'copy' command\n");
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // RENAME FILE COMMAND
                else if (commandEnter.startsWith("ren")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    try {
                        String oldName = tokenizer.nextToken();
                        String newName = tokenizer.nextToken();
                        File oldFile = new File(drive_Name + currentPath + "/" + oldName);
                        File newFile = new File(drive_Name + currentPath + "/" + newName);
                        if (oldFile.exists()) oldFile.renameTo(newFile);
                        else ta.append("Error: File '" + oldName + "' doesn't exist\n");
                    } catch (Exception e) {
                        ta.append("Error: Can't execute 'ren' command\n");
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // MAKE DIRECTORY COMMAND
                else if (commandEnter.startsWith("md")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    while (tokenizer.hasMoreTokens()) {
                        String token = tokenizer.nextToken();
                        try {
                            File md = new File(drive_Name + currentPath + "/" + token);
                            md.mkdir();
                        } catch (Exception e) {
                            ta.append("Error: Can't execute 'md' command\n");
                        }
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // DELETE FILE COMMAND
                else if (commandEnter.startsWith("kill")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    while (tokenizer.hasMoreTokens()) {
                        String token = tokenizer.nextToken();
                        try {
                            File killFile = new File(drive_Name + currentPath + "/" + token);
                            if (killFile.exists()) killFile.delete();
                            else ta.append("Error: File '" + token + "' doesn't exist\n");
                        } catch (Exception e) {
                            ta.append("Error: Can't execute 'kill' command\n");
                        }
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // EDIT COMMAND
                else if (commandEnter.startsWith("edit")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    currentContent = ta.getText();
                    try {
                        String token = tokenizer.nextToken();
                        FileInputStream fin = new FileInputStream(drive_Name + currentPath + "/" + token);
                        byte[] buffer = new byte[fin.available()];
                        fin.read(buffer);
                        ta.setText(new String(buffer));
                        fin.close();
                        currentFile = token;
                        editOn = true;
                        myFrame.setTitle("NetDemo Console - Edit Mode (Type 'exit' to quit) - " + currentFile);
                    } catch (Exception e) {
                        ta.append("Error: Can't open file for editing\n");
                    }
                    ta.requestFocus();
                }
                // LOCAL DATE COMMAND
                else if (commandEnter.equalsIgnoreCase("local")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    Date date = new Date();
                    DateFormat df = DateFormat.getDateTimeInstance(DateFormat.FULL, DateFormat.FULL, Locale.getDefault());
                    ta.append(df.format(date) + "\n\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // PROMPT COMMAND
                else if (commandEnter.startsWith("prompt")) {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    try {
                        prompt = tokenizer.nextToken();
                    } catch (Exception e) {
                        ta.append("Error: Parameter missing in 'prompt'\nUsage: prompt anyword\n");
                    }
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
                // QUIT COMMAND
                else if (commandEnter.equalsIgnoreCase("quit")) {
                    System.exit(0);
                }
                // DEFAULT CASE
                else {
                    ta.setEditable(true);
                    ta.append(commandEnter + "\n");
                    ta.append("Error: Illegal command call\n");
                    ta.append(currentPath + prompt);
                    ta.setEditable(false);
                }
            }
            tf.requestFocus();
        }
    }

    public void keyTyped(KeyEvent e) {}
    public void keyPressed(KeyEvent e) {
        if (!editOn) commandControl(e);
        else edit(e);
    }
    public void keyReleased(KeyEvent e) {}

    protected void edit(KeyEvent ke) {
        // Implement edit mode logic here if needed
        ta.append(ke.getKeyChar() + "");
    }

    public static void main(String args[]) {
        myFrame = new Frame("Molecule (NetDemo Console) - Type 'help' or '?' for Help");
        NetDemo nd = new NetDemo();
        myFrame.add(nd);
        myFrame.setSize(800, 600); // Increased size for full screen visibility
        myFrame.setLocation(100, 50);
        myFrame.setVisible(true);

        myFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }
}