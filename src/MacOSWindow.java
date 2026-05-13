public class MacOSWindow implements IWindow {

    @Override
    public void open() {
        System.out.println("MacOS window opened");
    }

    @Override
    public void close() {
        System.out.println("MacOS window closed");
    }

    @Override
    public void resize() {
        System.out.println("MacOS window resized");
    }
}