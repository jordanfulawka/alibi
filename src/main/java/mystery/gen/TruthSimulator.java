package mystery.gen;

import mystery.model.*;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class TruthSimulator {

    public static Room[] walkTo(Room start, Room target, int arriveSlot, Mansion mansion, Random rng) {

        Room[] path = new Room[Time.SLOTS];
        path[0] = start;
        for(int s = 1; s < Time.SLOTS; s++) {
            List<Room> options = mansion.moves(path[s-1]);
            if(s <= arriveSlot) {
                int left = arriveSlot - s;
                options = options.stream().filter((r) -> mansion.dist(r, target) <= left).toList();
            }
            path[s] = options.get(rng.nextInt(options.size()));
        }
        return path;
    }

    public static Room[] wander(Room start, Room crimeRoom, int crimeSlot, Mansion mansion, Random rng) {
        Room[] path = new Room[Time.SLOTS];
        path[0] = start;
        for(int s = 1; s < Time.SLOTS; s++) {
            List<Room> options = mansion.moves(path[s-1]);
            if(s >= crimeSlot) {
                options = options.stream().filter((r) -> r.id() != crimeRoom.id()).toList();
            }
            path[s] = options.get(rng.nextInt(options.size()));
        }
        return path;
    }

    public static Truth simulate(List<Person> cast, Crime crime, Mansion mansion, Random rng) {
        Room[][] positions = new Room[cast.size()][Time.SLOTS];

        Person killer = crime.killer();
        Person victim = crime.victim();

        for(int i = 0; i < cast.size(); i++) {
            Room startingRoom = mansion.getRooms().get(rng.nextInt(mansion.getRooms().size()));
            Person currentPerson = cast.get(i);
            Room[] path;
            if(currentPerson.equals(killer)) {
                path = walkTo(startingRoom, crime.room(), crime.slot(), mansion, rng);
            } else if(currentPerson.equals(victim)) {
                path = walkTo(startingRoom, crime.room(), crime.slot(), mansion, rng);
                Arrays.fill(path, crime.slot(), Time.SLOTS, crime.room());
            } else {
                path = wander(startingRoom, crime.room(), crime.slot(), mansion, rng);
            }

            positions[i] = path;
        }

        return new Truth(mansion, cast, crime, positions);
    }
}
