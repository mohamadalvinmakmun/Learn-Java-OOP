package programmer.zaman.now.data;

public class Application {

    public static final int PROCESSOR;

    static {
        System.out.println();
        PROCESSOR = Runtime.getRuntime().availableProcessors();
    }
}
