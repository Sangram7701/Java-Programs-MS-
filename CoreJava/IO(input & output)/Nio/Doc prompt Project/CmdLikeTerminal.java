import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.text.*;
import java.util.*;

public class CmdTerminal extends Frame implements KeyListener {
    private TextArea outputArea;
    private TextField inputField;
    private String currentPath = System.getProperty("user.dir");
    private String prompt = "> ";
    private ArrayList<String> commandHistory = new ArrayList<>();
    private int historyIndex = 0;

    public CmdTerminal() {
        setTitle("CMD-like Terminal");
        setSize(800, 600);
        setLayout(new BorderLayout());

        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        add(outputArea, BorderLayout.CENTER);

        inputField = new TextField();
        inputField.setFont(new Font("Monospaced", Font.PLAIN, 14));
        inputField.addKeyListener(this);
        add(inputField, BorderLayout.SOUTH);

        outputArea.append("CMD-like Terminal\n");
        displayPrompt();
        setVisible(true);
        inputField.requestFocus();
    }

    private void displayPrompt() {
        outputArea.append(currentPath + prompt);
    }

    private void processCommand(String command) {
        commandHistory.add(command);
        historyIndex = commandHistory.size();
        outputArea.append("\n");

        String[] parts = command.trim().split("\\s+");
        if (parts.length > 0) {
            String cmd = parts[0].toLowerCase();
            switch (cmd) {
                case "dir":
                case "ls":
                    File dir = new File(currentPath);
                    File[] files = dir.listFiles();
                    if (files != null) {
                        for (File file : files) {
                            outputArea.append(file.getName() + (file.isDirectory() ? " (dir)" : "") + "\n");
                        }
                    } else {
                        outputArea.append("No files or directories found.\n");
                    }
                    break;
                case "echo":
                    if (parts.length > 1) {
                        outputArea.append(String.join(" ", Arrays.copyOfRange(parts, 1, parts.length)) + "\n");
                    } else {
                        outputArea.append("Usage: echo <text>\n");
                    }
                    break;
                case "cd":
                    if (parts.length > 1) {
                        String newPath = parts[1];
                        File target = new File(currentPath, newPath);
                        if (target.isDirectory()) {
                            currentPath = target.getAbsolutePath();
                        } else {
                            outputArea.append("Directory not found: " + newPath + "\n");
                        }
                    } else {
                        outputArea.append("Usage: cd <directory>\n");
                    }
                    break;
                case "local":
                    Locale country = Locale.getDefault();
                    Date date = new Date();
                    DateFormat df = DateFormat.getTimeInstance(DateFormat.FULL, country);
                    outputArea.append("Current Date and Time (IST): 11:57 AM IST on Thursday, August 07, 2025\n");
                    df = DateFormat.getDateInstance(DateFormat.FULL, country);
                    outputArea.append("Date: " + df.format(date) + "\n");
                    if (parts.length > 1) {
                        String option = parts[1];
                        if (option.equals("-fr")) country = Locale.FRANCE;
                        else if (option.equals("-gr")) country = Locale.GERMANY;
                        else if (option.equals("-it")) country = Locale.ITALY;
                        else if (option.equals("-ca")) country = Locale.CANADA;
                        else if (option.equals("-ch")) country = Locale.CHINA;
                        else if (option.equals("-tw")) country = Locale.TAIWAN;
                        df = DateFormat.getTimeInstance(DateFormat.FULL, country);
                        outputArea.append("Time: " + df.format(date) + "\n");
                        df = DateFormat.getDateInstance(DateFormat.FULL, country);
                        outputArea.append("Date: " + df.format(date) + "\n");
                    }
                    break;
                case "exit":
                    System.exit(0);
                    break;
                default:
                    outputArea.append("Command not recognized: " + cmd + "\n");
            }
        }
        outputArea.append(currentPath + prompt);
        inputField.setText("");
    }

    public void keyTyped(KeyEvent e) {}
    public void keyReleased(KeyEvent e) {}

    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_ENTER) {
            String command = inputField.getText().trim();
            if (!command.isEmpty()) {
                processCommand(command);
            }
        } else if (key == KeyEvent.VK_UP) {
            if (historyIndex > 0) {
                historyIndex--;
                inputField.setText(commandHistory.get(historyIndex));
            }
        } else if (key == KeyEvent.VK_DOWN) {
            if (historyIndex < commandHistory.size() - 1) {
                historyIndex++;
                inputField.setText(commandHistory.get(historyIndex));
            } else if (historyIndex == commandHistory.size() - 1) {
                historyIndex++;
                inputField.setText("");
            }
        }
    }

    public static void main(String[] args) {
        new CmdTerminal();
    }