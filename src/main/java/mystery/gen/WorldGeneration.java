package mystery.gen;

import mystery.model.Crime;
import mystery.model.Mansion;
import mystery.model.Person;
import mystery.model.Room;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class WorldGeneration {

    private static final List<String> castNames = List.of("John", "Cindy", "Dave",
            "Adam", "Christopher", "Cassandra", "Owen", "Rowland", "Luca", "Cole");


    public static List<Person> pickCast(Random rng) {
        List<String> cast = new ArrayList<>(castNames);
        Collections.shuffle(cast, rng);

        List<Person> selectedCast = new ArrayList<>();
        for(int i = 0; i < 5; i++) {
            Person person = new Person(i, cast.get(i));
            selectedCast.add(person);
        }
        return selectedCast;
    }

    public static Crime pickCrime(Random rng, List<Person> cast, Mansion mansion) {

        Person victim = cast.getFirst();
        Person killer = cast.get(1 + rng.nextInt(4));
        Room room = mansion.getRooms().get(rng.nextInt(mansion.getRooms().size()));
        int slot = 4 + rng.nextInt(5);

        return new Crime(killer, victim, room, slot);

    }
}
