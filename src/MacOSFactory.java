public class MacOSFactory implements GUIFactory {

    @Override
    public IButton createButton() {
        return new MacOSButton();
    }

    @Override
    public IMenu createMenu() {
        return new MacOSMenu();
    }

    @Override
    public IWindow createWindow() {
        return new MacOSWindow();
    }
}