public class LinuxWindow implements IWindow {

    @Override
    public void open() {
        System.out.println("Linux window opened");
    }

    @Override
    public void close() {
        System.out.println("Linux window closed");
    }

    @Override
    public void resize() {
        System.out.println("Linux window resized");
    }
}