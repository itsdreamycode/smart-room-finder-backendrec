package azh.bkd.demo.repository;

import azh.bkd.demo.model.TimetableEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TimetableRepository
        extends JpaRepository<TimetableEntry, Long> {

    List<TimetableEntry> findByDepartmentIgnoreCase(String department);

    List<TimetableEntry> findByDepartmentIgnoreCaseAndSectionIgnoreCase(
            String department, String section);

    List<TimetableEntry> findByDepartmentIgnoreCaseAndDayIgnoreCase(
            String department, String day);

    List<TimetableEntry> findByRoomNoIgnoreCase(String roomNo);

    List<TimetableEntry> findByTeacherIgnoreCase(String teacher);
}
