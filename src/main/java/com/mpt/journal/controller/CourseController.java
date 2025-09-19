package com.mpt.journal.controller;

import com.mpt.journal.model.CourseModel;
import com.mpt.journal.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import com.mpt.journal.util.Page;
import com.mpt.journal.util.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping
    public String getAllCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String level,
            @RequestParam(required = false) Integer minCredits,
            @RequestParam(required = false) Integer maxCredits,
            @RequestParam(defaultValue = "false") boolean showDeleted,
            Model model) {

        // Создаем объект пагинации с минимальным размером страницы 10
        Pageable pageable = new Pageable(page, Math.max(size, 10), sortBy, sortDir);

        Page<CourseModel> coursesPage;
        
        if (search != null || department != null || level != null || minCredits != null || maxCredits != null) {
            // Применяем поиск и фильтрацию
            coursesPage = courseService.searchAndFilter(search, department, level, minCredits, maxCredits, pageable);
        } else if (showDeleted) {
            // Показываем все курсы (включая удаленные)
            coursesPage = courseService.findAll(pageable);
        } else {
            // Показываем только активные курсы
            coursesPage = courseService.findAllActive(pageable);
        }

        model.addAttribute("courses", coursesPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", coursesPage.getTotalPages());
        model.addAttribute("totalElements", coursesPage.getTotalElements());
        model.addAttribute("size", size);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("search", search);
        model.addAttribute("department", department);
        model.addAttribute("level", level);
        model.addAttribute("minCredits", minCredits);
        model.addAttribute("maxCredits", maxCredits);
        model.addAttribute("showDeleted", showDeleted);
        
        // Добавляем списки для фильтров
        model.addAttribute("departments", Arrays.asList("Математический факультет", "Факультет информатики", "Философский факультет"));
        model.addAttribute("levels", Arrays.asList("Bachelor", "Master", "PhD"));

        return "courseList";
    }

    @PostMapping("/add")
    public String addCourse(@RequestParam String name,
                           @RequestParam String description,
                           @RequestParam String department,
                           @RequestParam int credits,
                           @RequestParam String level,
                           @RequestParam String startDate,
                           @RequestParam String endDate) {
        CourseModel newCourse = new CourseModel();
        newCourse.setName(name);
        newCourse.setDescription(description);
        newCourse.setDepartment(department);
        newCourse.setCredits(credits);
        newCourse.setLevel(level);
        newCourse.setStartDate(LocalDate.parse(startDate));
        newCourse.setEndDate(LocalDate.parse(endDate));
        
        courseService.save(newCourse);
        return "redirect:/courses";
    }

    @PostMapping("/update")
    public String updateCourse(@RequestParam int id,
                              @RequestParam String name,
                              @RequestParam String description,
                              @RequestParam String department,
                              @RequestParam int credits,
                              @RequestParam String level,
                              @RequestParam String startDate,
                              @RequestParam String endDate) {
        CourseModel course = courseService.findById(id);
        if (course != null) {
            course.setName(name);
            course.setDescription(description);
            course.setDepartment(department);
            course.setCredits(credits);
            course.setLevel(level);
            course.setStartDate(LocalDate.parse(startDate));
            course.setEndDate(LocalDate.parse(endDate));
            courseService.save(course);
        }
        return "redirect:/courses";
    }

    @PostMapping("/delete")
    public String deleteCourse(@RequestParam int id) {
        courseService.deleteById(id);
        return "redirect:/courses";
    }

    @PostMapping("/soft-delete")
    public String softDeleteCourse(@RequestParam int id) {
        courseService.softDeleteById(id);
        return "redirect:/courses";
    }

    @PostMapping("/restore")
    public String restoreCourse(@RequestParam int id) {
        courseService.restoreById(id);
        return "redirect:/courses?showDeleted=true";
    }

    @PostMapping("/multiple-delete")
    public String multipleDeleteCourses(@RequestParam List<Integer> ids) {
        courseService.deleteByIds(ids);
        return "redirect:/courses";
    }

    @PostMapping("/multiple-soft-delete")
    public String multipleSoftDeleteCourses(@RequestParam List<Integer> ids) {
        courseService.softDeleteByIds(ids);
        return "redirect:/courses";
    }

    @PostMapping("/multiple-restore")
    public String multipleRestoreCourses(@RequestParam List<Integer> ids) {
        courseService.restoreByIds(ids);
        return "redirect:/courses?showDeleted=true";
    }

    @GetMapping("/edit/{id}")
    @ResponseBody
    public CourseModel getCourseForEdit(@PathVariable int id) {
        return courseService.findById(id);
    }
}
