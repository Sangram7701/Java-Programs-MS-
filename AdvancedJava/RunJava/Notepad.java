class Notepad {
    public static void main(String s[]) {
        Runtime rt = Runtime.getRuntime();

        try {
            rt.exec("notepad.exe"); // Launch Notepad
            // rt.exec("C:\\Program Files (x86)\\Google\\Chrome\\Application\\chrome.exe"); // Launch Chrome
            rt.exec("C:\\Windows\\explorer.exe"); // Launch File Explorer
            rt.exec("control.exe"); // Launch Control Panel
            rt.exec("calc.exe"); // Launch Calculator
            // rt.exec("C:\\Program Files (x86)\\Microsoft Office\\Office16\\winword.exe"); // Launch Word

        } catch(Exception e) {
            System.out.println(e);
        }

        System.out.println("hello");
    }
}
