package azh.bkd.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "timetable_entries")
public class TimetableEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String department;
    private String section;
    private String subjectCode;
    private String subjectName;
    private String teacher;
    private String day;
    private String startTime;
    private String endTime;
    private String roomNo;
    private String termLabel;

    public TimetableEntry() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDepartment() { return department; }
    public void setDepartment(String value) { department = value; }

    public String getSection() { return section; }
    public void setSection(String value) { section = value; }

    public String getSubjectCode() { return subjectCode; }
    public void setSubjectCode(String value) { subjectCode = value; }

    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String value) { subjectName = value; }

    public String getTeacher() { return teacher; }
    public void setTeacher(String value) { teacher = value; }

    public String getDay() { return day; }
    public void setDay(String value) { day = value; }

    public String getStartTime() { return startTime; }
    public void setStartTime(String value) { startTime = value; }

    public String getEndTime() { return endTime; }
    public void setEndTime(String value) { endTime = value; }

    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String value) { roomNo = value; }

    public String getTermLabel() { return termLabel; }
    public void setTermLabel(String value) { termLabel = value; }
}
