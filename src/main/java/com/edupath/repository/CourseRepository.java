package com.edupath.repository;
import com.edupath.model.Course;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {
    private final List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        courses.add(new Course("IELTS-6.5", "Luyện thi IELTS 6.5+", "Advanced", 5000000, "Lộ trình cam kết đầu ra 6.5", "Mr. John", "3 tháng", true, 20, "2026-05-01"));
        courses.add(new Course("TOEIC-500", "TOEIC Căn bản 500+", "Intermediate", 3000000, "Lấy lại căn bản ngữ pháp", "Ms. Hoa", "2 tháng", false, 0, "2026-06-15"));
        courses.add(new Course("COMM-01", "Tiếng Anh Giao Tiếp", "Beginner", 2500000, "Giao tiếp phản xạ", "Mr. David", "2.5 tháng", false, 10, "2026-05-10"));
        courses.add(new Course("IELTS-7.0", "IELTS Master 7.0+", "Advanced", 7000000, "Luyện chuyên sâu 4 kỹ năng", "Ms. Sarah", "4 tháng", false, 5, "2026-07-01"));
        courses.add(new Course("KID-01", "Tiếng Anh Trẻ Em", "Beginner", 1500000, "Vừa học vừa chơi", "Ms. Lan", "1 tháng", false, 0, "2026-05-20"));
    }

    public List<Course> findAll() { return courses; }

    public void deleteById(String id) {
        courses.removeIf(c -> c.getId().equals(id));
    }
}