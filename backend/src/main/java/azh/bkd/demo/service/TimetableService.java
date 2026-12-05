package azh.bkd.demo.service;

import azh.bkd.demo.model.TimetableEntry;
import azh.bkd.demo.repository.TimetableRepository;

import org.apache.commons.csv.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalTime;
import java.util.*;

@Service
public class TimetableService {

    private final TimetableRepository repository;

    private static final Set<String> REQUIRED = Set.of(
        "department", "section", "subjectCode", "subjectName",
        "teacher", "day", "startTime", "endTime", "roomNo", "termLabel"
    );

    public TimetableService(TimetableRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Map<String, Object> importCsv(MultipartFile file)
            throws Exception {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("CSV file is empty.");
        }

        if (file.getSize() > 5 * 1024 * 1024) {
            throw new IllegalArgumentException("CSV must not exceed 5 MB.");
        }

        List<TimetableEntry> entries = new ArrayList<>();

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .setIgnoreEmptyLines(true)
                .get();

        try (CSVParser parser = format.parse(
                new InputStreamReader(
                    file.getInputStream(), StandardCharsets.UTF_8))) {

            if (!parser.getHeaderMap().keySet().containsAll(REQUIRED)) {
                throw new IllegalArgumentException(
                    "Required headers: " + REQUIRED);
            }

            for (CSVRecord record : parser) {
                TimetableEntry e = new TimetableEntry();

                e.setDepartment(record.get("department").trim());
                e.setSection(record.get("section").trim());
                e.setSubjectCode(record.get("subjectCode").trim());
                e.setSubjectName(record.get("subjectName").trim());
                e.setTeacher(record.get("teacher").trim());
                e.setDay(record.get("day").trim());
                e.setStartTime(record.get("startTime").trim());
                e.setEndTime(record.get("endTime").trim());
                e.setRoomNo(record.get("roomNo").trim());
                e.setTermLabel(record.get("termLabel").trim());

                if (e.getDepartment().isBlank()
                    || e.getSection().isBlank()
                    || e.getSubjectCode().isBlank()
                    || e.getDay().isBlank()
                    || e.getTermLabel().isBlank()) {
                    throw new IllegalArgumentException(
                        "Required values missing at CSV row "
                        + record.getRecordNumber());
                }

                LocalTime start = LocalTime.parse(e.getStartTime());
                LocalTime end = LocalTime.parse(e.getEndTime());

                if (!start.isBefore(end)) {
                    throw new IllegalArgumentException(
                        "Invalid time range at CSV row "
                        + record.getRecordNumber());
                }

                entries.add(e);
            }
        }

        if (entries.isEmpty()) {
            throw new IllegalArgumentException("CSV contains no timetable rows.");
        }

        repository.deleteAllInBatch();
        repository.saveAll(entries);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("message", "Timetable import successful.");
        result.put("imported", entries.size());

        return result;
    }

    public List<TimetableEntry> getAll() {
        return repository.findAll();
    }

    public List<TimetableEntry> byDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }

    public List<TimetableEntry> bySection(
            String department, String section) {
        return repository
            .findByDepartmentIgnoreCaseAndSectionIgnoreCase(
                department, section);
    }

    public List<TimetableEntry> byDay(String department, String day) {
        return repository
            .findByDepartmentIgnoreCaseAndDayIgnoreCase(department, day);
    }

    public List<TimetableEntry> byRoom(String roomNo) {
        return repository.findByRoomNoIgnoreCase(roomNo);
    }

    public List<TimetableEntry> byTeacher(String teacher) {
        return repository.findByTeacherIgnoreCase(teacher);
    }
}
