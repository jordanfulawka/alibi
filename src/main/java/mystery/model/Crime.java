package mystery.model;

public record Crime(Person killer, Person victim, Room room, int slot) {
}
