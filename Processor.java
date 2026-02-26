package Exercise2_OOPRoomSolution;

import java.util.*;

public class Processor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RoomList room = new RoomList();
        int next = 1;
        do {
            System.out.println("0. Exit program. "
                    + "\n1. Add a room. "
                    + "\n2. Update a room. "
                    + "\n3. Find room by id. "
                    + "\n5. Display all room. "
                    + "\n6. Count each room individually. ");
            int choice = sc.nextInt();
            switch (choice) {

                case 0:
                    System.out.println("Exit program");
                    break;
                case 1:
                    System.out.print("Enter a MeetingRoom(1) /BedRoom (2): ");
                    switch (sc.nextInt()) {
                        case 1:
                            MeetingRoom m = new MeetingRoom();
                            m.addRoom();
                            room.addRoom(m);
                            break;
                        case 2:
                            BedRoom bed = new BedRoom();
                            bed.addRoom();
                            room.addRoom(bed);
                            break;
                    }
                    System.out.println("Success");
                    break;
                case 2:
                    sc.nextLine();
                    System.out.println("Enter id to update: ");
                    room.updateRoom(sc.nextLine());
                    break;
                case 3:
                    sc.nextLine();
                    System.out.println("Enter a id to find: ");
                    room.findRoomById(sc.nextLine());
                    break;
                case 4:
                    sc.nextLine();
                    System.out.println("Enter id to delete: ");
                    room.deleteRoom(sc.nextLine());
                    System.out.println("Success");
                    break;
                case 5:

                    System.out.println("All rooms: ");
                    room.displayAllRooms();
                    break;
                case 6:
                    room.countRooms();
                    break;
                default:
            }
            if (choice == 0) {
                break;
            }
            System.out.println("Continue ? 1 yes / 0 no: ");
            next = sc.nextInt();
        } while (next != 0);
    }
}
