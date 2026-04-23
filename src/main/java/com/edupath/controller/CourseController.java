package com.edupath.controller;

import com.edupath.model.Course;
import com.edupath.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/course")
public class CourseController {

    @Autowired private CourseService courseService;

    // Chức năng 2: Danh sách và Lọc [cite: 97-104]
    @GetMapping("/list")
    public String listCourses(
            @RequestParam(value = "level", defaultValue = "") String level,
            @RequestParam(value = "maxFee", required = false) Double maxFee,
            Model model) {
        model.addAttribute("courses", courseService.filterCourses(level, maxFee));
        model.addAttribute("currentLevel", level);
        model.addAttribute("currentMaxFee", maxFee);
        return "course-list";
    }

    // Chức năng 3: Xem chi tiết [cite: 105-109]
    @GetMapping("/detail/{id}")
    public String courseDetail(@PathVariable("id") String id, Model model) {
        model.addAttribute("course", courseService.getById(id));
        return "course-detail";
    }

    // Chức năng 4: Form cập nhật [cite: 110-114]
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") String id, Model model) {
        model.addAttribute("course", courseService.getById(id));
        return "course-edit";
    }

    // Chức năng 4: Xử lý cập nhật (PRG Pattern) [cite: 113, 114]
    @PostMapping("/edit")
    public String processEdit(@ModelAttribute Course course, RedirectAttributes redirectAttrs) {
        courseService.updateCourse(course);
        redirectAttrs.addFlashAttribute("successMsg", "Cập nhật thành công!");
        return "redirect:/course/list";
    }

    // Chức năng 5: Xóa/Lưu trữ (Delete Logic) [cite: 115-118]
    @PostMapping("/delete/{id}")
    public String deleteCourse(@PathVariable("id") String id, RedirectAttributes redirectAttrs) {
        boolean isDeleted = courseService.deleteCourse(id);
        if (isDeleted) {
            redirectAttrs.addFlashAttribute("successMsg", "Đã hủy khóa học thành công!");
        } else {
            // Bẫy lỗi nghiệp vụ khi count > 0
            redirectAttrs.addFlashAttribute("errorMsg", "Không thể hủy khóa học đã có học viên đăng ký");
        }
        return "redirect:/course/list";
    }
}