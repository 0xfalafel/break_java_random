import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

class HelloWorld {
    public static void main(String[] args) {
        var random = new Random(22);
        int v1 = random.nextInt();
        int v2 = random.nextInt();

        System.out.println("v1: " + v1);
        System.out.println("v2: " + v2);

        var my_random = new MyRng(22);
        int b1 = my_random.nextInt();
        int b2 = my_random.nextInt();

        System.out.println("b1: " + b1);
        System.out.println("b2: " + b2);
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

    public int nextInt() {
        return this.next(32);
    }

    private int next(int bits) {
        long oldseed, nextseed;
        AtomicLong seed = this.seed;
        do {
            oldseed = seed.get();
            nextseed = (oldseed * multiplier + addend) & mask;
        } while (!seed.compareAndSet(oldseed, nextseed));
        return (int)(nextseed >>> (48 - bits));
    }

}