import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

class HelloWorld {
    private static final long multiplier = 0x5DEECE66DL;
    private static final long addend = 0xBL;
    private static final long mask = (1L << 48) - 1;

    public static void main(String[] args) {
        long s = 22;
        var random = new Random(s);
        long v1 = random.nextInt();
        long v2 = random.nextInt();

        System.out.println("v1: " + v1);
        System.out.println("v2: " + v2);

        // nextseed = (oldseed * multiplier + addend) & mask;
        // return (int)(nextseed >>> (16));
 
        // Find the seed
        for (int i = 0; i < 65536; i++) {
            // Treat v1 as unsigned 32-bit, shift to rebuild the 48-bit nextseed candidate
            long seed = ((v1 & 0xffffffffL) << 16) | i;
            // Compare using unsigned 32-bit value for v2 as well
            if ((((seed * multiplier + addend) & mask) >>> 16) == (v2 & 0xffffffffL)) {
                System.out.println("Seed found: " + seed);
                break;
            }
        }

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
        System.out.println("initialized seed: " + this.seed.get());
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
        System.out.println("oldseed: "+ seed);
        do {
            oldseed = seed.get();
            nextseed = (oldseed * multiplier + addend) & mask;
            System.out.println("nextseed: " + nextseed);
            System.out.println("returned int: " + (int)(nextseed >> 16));

        } while (!seed.compareAndSet(oldseed, nextseed));
        return (int)(nextseed >>> (48 - bits));
    }

}