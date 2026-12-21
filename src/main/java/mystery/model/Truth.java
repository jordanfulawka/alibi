package mystery.model;

import java.util.List;

public record Truth(Mansion mansion, List<Person> people, Crime crime, Room[][] positions) {
    // positions[personId][slot]
    public Room where(Person p, int slot) {
        return positions[p.id()][slot];
    }
}
