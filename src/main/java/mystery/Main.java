package mystery;

import mystery.gen.WorldGeneration;
import mystery.model.Mansion;
import mystery.model.Person;

import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Main {
    public static void main(String[] args) {

        Long seedArg = null;
        boolean debug = false;
        for(int i = 0; i < args.length; i++) {
            if(args[i].equals("--seed")) seedArg = Long.parseLong(args[++i]);
            if(args[i].equals("--debug")) debug = true;
        }

        long seed = seedArg != null ? seedArg : ThreadLocalRandom.current().nextLong();
        System.out.println("Current seed: " + seed);

        Mansion mansion = Mansion.defaultLayout();

        Random random = new Random(seed);

//        System.out.println(WorldGeneration.pickCast(random));

        List<Person> cast = WorldGeneration.pickCast(random);

        System.out.println(WorldGeneration.pickCrime(random, cast, mansion));



    }
}
