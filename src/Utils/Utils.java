package Utils;

public class Utils {

    public static String limpiaPantalla() {
        String espacios = "";
        for (int i = 0; i < 50; i++) {
            espacios += "\n";
        }
        return espacios;
    }

    public static void pausa(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
