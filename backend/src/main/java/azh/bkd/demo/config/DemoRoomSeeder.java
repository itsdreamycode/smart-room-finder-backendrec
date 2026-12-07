package azh.bkd.demo.config;

import azh.bkd.demo.model.Room;
import azh.bkd.demo.repository.RoomRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DemoRoomSeeder {

    @Bean
    CommandLineRunner seedDemoRooms(RoomRepository roomRepository) {
        return args -> {

            int inserted = 0;

            for (int floor = 1; floor <= 3; floor++) {

                int start = (floor == 1) ? 1 : (floor - 2) * 100 + 101;
                int end = (floor == 1) ? 12 : (floor - 2) * 100 + 117;

                for (int number = start; number <= end; number++) {

                    String roomNo = String.format("%03d", number);

                    if (roomRepository.findByRoomNo(roomNo) != null) {
                        continue;
                    }

                    Room room = new Room();

                    room.setRoomNo(roomNo);
                    room.setBlockName("Arfa Kareem B Block");
                    room.setFloorNo(String.valueOf(floor));
                    room.setDepartment("CS");
                    room.setRoomType("LECTURE");
                    room.setCapacity(40);
                    room.setStatus("AVAILABLE");
                    room.setTimeSlot("08:40-19:30");
                    room.setAvailable(true);
                    room.setActive(true);

                    roomRepository.save(room);
                    inserted++;
                }
            }

            System.out.println(
                "AZHly demo rooms seeded: " + inserted
            );
        };
    }
}
