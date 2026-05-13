public class Main {

    public static void main(String[] args) {
        GUIFactory factory;

        String os = "Windows";

        if (os.equalsIgnoreCase("Windows")) {

            factory = new WindowsFactory();

        } else if (os.equalsIgnoreCase("MacOS")) {
            factory = new MacOSFactory();

        } else if (os.equalsIgnoreCase("Linux")) {
            factory = new LinuxFactory();

        } else {
            throw new RuntimeException("Unknown operating system");
        }

        Application app = new Application(factory);

        app.renderUI();
    }
}




