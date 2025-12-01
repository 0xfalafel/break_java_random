import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

class HelloWorld {
    public static void main(String[] args) {
        var random = new Random(22);
        int v1 = random.nextInt();
        int v2 = random.nextInt();

        System.out.println("v1: " + v1);
        System.out.println("v2: " + v2);
    }
}

class MyRng {
    private static final long multiplier = 0x5DEECE66DL;
    private static final long addend = 0xBL;
    private static final long mask = (1L << 48) - 1;

    private final AtomicLong seed;

    public MyRng(long seed) {
        this.seed = new AtomicLong(initialScramble(seed));
    }

    private static long initialScramble(long seed) {
        return (seed ^ multiplier) & mask;
    }

}