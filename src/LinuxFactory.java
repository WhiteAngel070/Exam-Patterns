public class LinuxFactory implements GUIFactory {

    @Override
    public IButton createButton() {
        return new LinuxButton();
    }

    @Override
    public IMenu createMenu() {
        return new LinuxMenu();
    }

    @Override
    public IWindow createWindow() {
        return new LinuxWindow();
    }
}