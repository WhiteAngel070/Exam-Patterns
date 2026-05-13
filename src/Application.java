public class Application {

    private IButton button;
    private IMenu menu;
    private IWindow window;

    public Application(GUIFactory factory) {

        button = factory.createButton();
        menu = factory.createMenu();
        window = factory.createWindow();
    }

    public void renderUI() {

        button.render();

        menu.showMenu();

        window.open();
        window.resize();
        window.close();
    }
}