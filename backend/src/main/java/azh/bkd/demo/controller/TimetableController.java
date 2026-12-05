package azh.bkd.demo.controller;

import azh.bkd.demo.model.TimetableEntry;
import azh.bkd.demo.service.TimetableService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/timetable")
public class TimetableController {

    private final TimetableService service;

    public TimetableController(TimetableService service) {
        this.service = service;
    }

    @PostMapping("/import")
    public ResponseEntity<?> importCsv(
            @RequestParam("file") MultipartFile file) {
        try {
            return ResponseEntity.ok(service.importCsv(file));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(
                Map.of("message",
                    e.getMessage() == null
                    ? "Timetable import failed."
                    : e.getMessage()));
        }
    }

    @GetMapping
    public List<TimetableEntry> getAll() {
        return service.getAll();
    }

    @GetMapping("/department/{department}")
    public List<TimetableEntry> byDepartment(
            @PathVariable String department) {
        return service.byDepartment(department);
    }

    @GetMapping("/section")
    public List<TimetableEntry> bySection(
            @RequestParam String department,
            @RequestParam String section) {
        return service.bySection(department, section);
    }

    @GetMapping("/day")
    public List<TimetableEntry> byDay(
            @RequestParam String department,
            @RequestParam String day) {
        return service.byDay(department, day);
    }

    @GetMapping("/room/{roomNo}")
    public List<TimetableEntry> byRoom(@PathVariable String roomNo) {
        return service.byRoom(roomNo);
    }

    @GetMapping("/teacher")
    public List<TimetableEntry> byTeacher(
            @RequestParam String name) {
        return service.byTeacher(name);
    }
}
