package com.edupath.service;
import com.edupath.model.Course;
import com.edupath.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {
    @Autowired private CourseRepository repo;

    public List<Course> filterCourses(String level, Double maxFee) {
        return repo.findAll().stream()
                .filter(c -> level.isEmpty() || c.getLevel().equalsIgnoreCase(level))
                .filter(c -> maxFee == null || c.getFee() <= maxFee)
                .collect(Collectors.toList());
    }

    public Course getById(String id) {
        return repo.findAll().stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }

    public void updateCourse(Course updatedCourse) {
        Course existing = getById(updatedCourse.getId());
        if (existing != null) {
            existing.setFee(updatedCourse.getFee()); // Chỉ cho phép sửa học phí và ngày [cite: 112]
            existing.setStartDate(updatedCourse.getStartDate());
        }
    }

    public boolean deleteCourse(String id) {
        Course course = getById(id);
        if (course != null && course.getStudentCount() == 0) { // Bẫy nghiệp vụ
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}