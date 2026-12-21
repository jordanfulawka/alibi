package mystery;

import mystery.model.Mansion;
import mystery.model.Room;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(args));

        List<Room> rooms = new ArrayList<>(List.of(
                new Room(0, "Study"),
                new Room(1, "Hallway"),
                new Room(2, "Kitchen"),
                new Room(3, "Library"),
                new Room(4, "Lounge"),
                new Room(5, "Conservatory")
        ));
        boolean[][] adjacencyMatrix = {
                {true,true,false,true,false,false},
                {true,true,true,false,true,false},
                {false,true,true,false,false,true},
                {true,false,false,true,true,false},
                {false,true,false,true,true,true},
                {false,false,true,false,true,true}
        };
        Mansion mansion = new Mansion(rooms, adjacencyMatrix);

    }
}
