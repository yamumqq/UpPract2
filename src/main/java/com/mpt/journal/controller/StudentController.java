package com.mpt.journal.controller;

import com.mpt.journal.model.StudentModel;
import com.mpt.journal.service.StudentService;
import com.mpt.journal.util.Page;
import com.mpt.journal.util.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;


//Основная бизнес-логика нашего проекта
@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/students")
    public String getAllStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String nameFilter,
            @RequestParam(required = false) String lastNameFilter,
            @RequestParam(defaultValue = "false") boolean showDeleted,
            Model model) {

        // Создаем объект пагинации с минимальным размером страницы 10
        Pageable pageable = new Pageable(page, Math.max(size, 10), sortBy, sortDir);

        Page<StudentModel> studentsPage;
        
        if (search != null || nameFilter != null || lastNameFilter != null) {
            // Применяем поиск и фильтрацию
            studentsPage = studentService.searchAndFilter(search, nameFilter, lastNameFilter, pageable);
        } else if (showDeleted) {
            // Показываем всех студентов (включая удаленных)
            studentsPage = studentService.findAll(pageable);
        } else {
            // Показываем только активных студентов
            studentsPage = studentService.findAllActive(pageable);
        }

        model.addAttribute("students", studentsPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", studentsPage.getTotalPages());
        model.addAttribute("totalElements", studentsPage.getTotalElements());
        model.addAttribute("size", size);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("search", search);
        model.addAttribute("nameFilter", nameFilter);
        model.addAttribute("lastNameFilter", lastNameFilter);
        model.addAttribute("showDeleted", showDeleted);

        return "studentList";
    }

    @PostMapping("/students/add")
    public String addStudent(@RequestParam String name,
                             @RequestParam String lastName,
                             @RequestParam String firstName,
                             @RequestParam String middleName) {
        StudentModel newStudent = new StudentModel(0, name, lastName, firstName, middleName); // тут мы получаем данные с главных полей, id задается автоматически из нашего репозитория
        studentService.addStudent(newStudent); // добавление студента в оперативную память(после перезапуска проекта, все данные стираются)
        return "redirect:/students"; // Здесь мы с вами используем redirect на наш GetMapping, чтобы не создавать много однотипных страниц, считай просто презагружаем страницу с новыми данными
    }

    @PostMapping("/students/update")
    public String updateStudent(@RequestParam int id,
                                @RequestParam String name,
                                @RequestParam String lastName,
                                @RequestParam String firstName,
                                @RequestParam String middleName) {
        StudentModel updatedStudent = new StudentModel(id, name, lastName, firstName, middleName); // Получаем новые данные из полей для обновления
        studentService.updateStudent(updatedStudent); // Ссылаемся на наш сервис для обновления по id
        return "redirect:/students"; // Здесь мы с вами используем redirect на наш GetMapping, чтобы не создавать много однотипных страниц, считай просто презагружаем страницу с новыми данными
    }

    @PostMapping("/students/delete")
    public String deleteStudent(@RequestParam int id) {
        studentService.deleteStudent(id); // Ссылаемся на наш сервис для удаления по id
        return "redirect:/students"; // Здесь мы с вами используем redirect на наш GetMapping, чтобы не создавать много однотипных страниц, считай просто презагружаем страницу с новыми данными
    }

    @PostMapping("/students/soft-delete")
    public String softDeleteStudent(@RequestParam int id) {
        studentService.softDeleteStudent(id);
        return "redirect:/students";
    }

    @PostMapping("/students/restore")
    public String restoreStudent(@RequestParam int id) {
        studentService.restoreStudent(id);
        return "redirect:/students?showDeleted=true";
    }

    @PostMapping("/students/multiple-delete")
    public String multipleDeleteStudents(@RequestParam List<Integer> ids) {
        studentService.deleteStudents(ids);
        return "redirect:/students";
    }

    @PostMapping("/students/multiple-soft-delete")
    public String multipleSoftDeleteStudents(@RequestParam List<Integer> ids) {
        studentService.softDeleteStudents(ids);
        return "redirect:/students";
    }

    @PostMapping("/students/multiple-restore")
    public String multipleRestoreStudents(@RequestParam List<Integer> ids) {
        studentService.restoreStudents(ids);
        return "redirect:/students?showDeleted=true";
    }

    @GetMapping("/students/edit/{id}")
    @ResponseBody
    public StudentModel getStudentForEdit(@PathVariable int id) {
        return studentService.findStudentById(id);
    }
}
