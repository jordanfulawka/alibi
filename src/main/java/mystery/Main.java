package mystery;

import mystery.gen.TruthPrinter;
import mystery.gen.TruthSimulator;
import mystery.gen.WorldGeneration;
import mystery.model.Crime;
import mystery.model.Mansion;
import mystery.model.Person;
import mystery.model.Truth;

import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Main {
    public static void main(String[] args) {

        Long seedArg = null;
        boolean debug = false;
        for(int i = 0; i < args.length; i++) {
            if(args[i].equals("--seed") && (i + 1 < args.length)) seedArg = Long.parseLong(args[++i]);
            if(args[i].equals("--debug")) debug = true;
        }

        long seed = seedArg != null ? seedArg : ThreadLocalRandom.current().nextLong();
        System.out.println("Current seed: " + seed);
        Mansion mansion = Mansion.defaultLayout();
        Random random = new Random(seed);
        List<Person> cast = WorldGeneration.pickCast(random);
        Crime crime = WorldGeneration.pickCrime(random, cast, mansion);

        Truth truth = TruthSimulator.simulate(cast, crime, mansion, random);

        if(debug) {
            TruthPrinter.print(truth);
        }



    }
}
