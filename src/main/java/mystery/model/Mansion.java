package mystery.model;

import java.util.*;

public final class Mansion {
    private final List<Room> rooms;
    private final boolean[][] adjacent;
    private final int[][] dist;
    // [roomName, index]
    // [study, 0], [hallway, 1], [kitchen, 2], [library, 3], [lounge, 4], [conservatory, 5]

    public Mansion(List<Room> rooms, boolean[][] adjacent) {
        this.rooms = rooms;
        this.adjacent = adjacent;

        dist = new int[6][6];;
        for(int[] row : dist) {
            Arrays.fill(row, -1);
        }

        for(int i = 0; i < rooms.size(); i++) {

            Deque<Integer> queue = new ArrayDeque<>();
            dist[i][i] = 0;
            int[] row = dist[i];
            queue.add(i);

            while(!queue.isEmpty()) {
                int currentRoom = queue.poll();
                boolean[] adjacentRooms = adjacent[currentRoom];

                for(int j = 0; j < adjacentRooms.length; j++) {
                    if(adjacentRooms[j] && row[j] == -1) {
                        queue.add(j);
                        row[j] = row[currentRoom] + 1;
                    }
                }
            }
        }
    }

    public List<Room> moves(Room from) {
        int roomIndex = rooms.indexOf(from);
        boolean[] adjacentRooms = adjacent[roomIndex];

        List<Room> roomsToMoveTo = new ArrayList<>();

        for(int i = 0; i < adjacentRooms.length; i++) {
            if(adjacentRooms[i]) {
                roomsToMoveTo.add(rooms.get(i));
            }
        }
        return roomsToMoveTo;
    }

    public boolean canMove(Room a, Room b) {
        return adjacent[a.id()][b.id()];
    }

    public int dist(Room a, Room b) {
        return dist[a.id()][b.id()];
    }


}
