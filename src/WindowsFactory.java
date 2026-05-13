public class WindowsFactory implements GUIFactory {

    @Override
    public IButton createButton() {
        return new WindowsButton();
    }

    @Override
    public IMenu createMenu() {
        return new WindowsMenu();
    }

    @Override
    public IWindow createWindow() {
        return new WindowsWindow();
    }
}