public class WindowsWindow implements IWindow {

    @Override
    public void open() {
        System.out.println("Windows window opened");
    }

    @Override
    public void close() {
        System.out.println("Windows window closed");
    }

    @Override
    public void resize() {
        System.out.println("Windows window resized");
    }
}
