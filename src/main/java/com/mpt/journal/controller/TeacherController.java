package com.mpt.journal.controller;

import com.mpt.journal.model.TeacherModel;
import com.mpt.journal.service.TeacherService;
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
@RequestMapping("/teachers")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    @GetMapping
    public String getAllTeachers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "lastName") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String position,
            @RequestParam(required = false) String degree,
            @RequestParam(required = false) Integer minExperience,
            @RequestParam(required = false) Integer maxExperience,
            @RequestParam(defaultValue = "false") boolean showDeleted,
            Model model) {

        // Создаем объект пагинации с минимальным размером страницы 10
        Pageable pageable = new Pageable(page, Math.max(size, 10), sortBy, sortDir);

        Page<TeacherModel> teachersPage;
        
        if (search != null || department != null || position != null || degree != null || 
            minExperience != null || maxExperience != null) {
            // Применяем поиск и фильтрацию
            teachersPage = teacherService.searchAndFilter(search, department, position, degree, 
                                                        minExperience, maxExperience, pageable);
        } else if (showDeleted) {
            // Показываем всех преподавателей (включая удаленных)
            teachersPage = teacherService.findAll(pageable);
        } else {
            // Показываем только активных преподавателей
            teachersPage = teacherService.findAllActive(pageable);
        }

        model.addAttribute("teachers", teachersPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", teachersPage.getTotalPages());
        model.addAttribute("totalElements", teachersPage.getTotalElements());
        model.addAttribute("size", size);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("search", search);
        model.addAttribute("department", department);
        model.addAttribute("position", position);
        model.addAttribute("degree", degree);
        model.addAttribute("minExperience", minExperience);
        model.addAttribute("maxExperience", maxExperience);
        model.addAttribute("showDeleted", showDeleted);
        
        // Добавляем списки для фильтров
        model.addAttribute("departments", Arrays.asList("Математический факультет", "Факультет информатики", "Философский факультет"));
        model.addAttribute("positions", Arrays.asList("Professor", "Associate Professor", "Assistant Professor", "Lecturer"));
        model.addAttribute("degrees", Arrays.asList("PhD", "Master", "Bachelor"));

        return "teacherList";
    }

    @PostMapping("/add")
    public String addTeacher(@RequestParam String firstName,
                            @RequestParam String lastName,
                            @RequestParam String middleName,
                            @RequestParam String email,
                            @RequestParam String phone,
                            @RequestParam String department,
                            @RequestParam String position,
                            @RequestParam String degree,
                            @RequestParam int experienceYears,
                            @RequestParam String hireDate) {
        TeacherModel newTeacher = new TeacherModel();
        newTeacher.setFirstName(firstName);
        newTeacher.setLastName(lastName);
        newTeacher.setMiddleName(middleName);
        newTeacher.setEmail(email);
        newTeacher.setPhone(phone);
        newTeacher.setDepartment(department);
        newTeacher.setPosition(position);
        newTeacher.setDegree(degree);
        newTeacher.setExperienceYears(experienceYears);
        newTeacher.setHireDate(LocalDate.parse(hireDate));
        
        teacherService.save(newTeacher);
        return "redirect:/teachers";
    }

    @PostMapping("/update")
    public String updateTeacher(@RequestParam int id,
                               @RequestParam String firstName,
                               @RequestParam String lastName,
                               @RequestParam String middleName,
                               @RequestParam String email,
                               @RequestParam String phone,
                               @RequestParam String department,
                               @RequestParam String position,
                               @RequestParam String degree,
                               @RequestParam int experienceYears,
                               @RequestParam String hireDate) {
        TeacherModel teacher = teacherService.findById(id);
        if (teacher != null) {
            teacher.setFirstName(firstName);
            teacher.setLastName(lastName);
            teacher.setMiddleName(middleName);
            teacher.setEmail(email);
            teacher.setPhone(phone);
            teacher.setDepartment(department);
            teacher.setPosition(position);
            teacher.setDegree(degree);
            teacher.setExperienceYears(experienceYears);
            teacher.setHireDate(LocalDate.parse(hireDate));
            teacherService.save(teacher);
        }
        return "redirect:/teachers";
    }

    @PostMapping("/delete")
    public String deleteTeacher(@RequestParam int id) {
        teacherService.deleteById(id);
        return "redirect:/teachers";
    }

    @PostMapping("/soft-delete")
    public String softDeleteTeacher(@RequestParam int id) {
        teacherService.softDeleteById(id);
        return "redirect:/teachers";
    }

    @PostMapping("/restore")
    public String restoreTeacher(@RequestParam int id) {
        teacherService.restoreById(id);
        return "redirect:/teachers?showDeleted=true";
    }

    @PostMapping("/multiple-delete")
    public String multipleDeleteTeachers(@RequestParam List<Integer> ids) {
        teacherService.deleteByIds(ids);
        return "redirect:/teachers";
    }

    @PostMapping("/multiple-soft-delete")
    public String multipleSoftDeleteTeachers(@RequestParam List<Integer> ids) {
        teacherService.softDeleteByIds(ids);
        return "redirect:/teachers";
    }

    @PostMapping("/multiple-restore")
    public String multipleRestoreTeachers(@RequestParam List<Integer> ids) {
        teacherService.restoreByIds(ids);
        return "redirect:/teachers?showDeleted=true";
    }

    @GetMapping("/edit/{id}")
    @ResponseBody
    public TeacherModel getTeacherForEdit(@PathVariable int id) {
        return teacherService.findById(id);
    }
}
