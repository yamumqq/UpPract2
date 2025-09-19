package com.mpt.journal.service;

import com.mpt.journal.model.StudentModel;
import com.mpt.journal.repository.InMemoryStudentRepository;
import com.mpt.journal.util.Page;
import com.mpt.journal.util.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


//Сервисный слой отвечает за бизнес-логику приложения. Он использует репозиторий для выполнения операций с данными и может включать дополнительные проверки или преобразования данных
//так же мы тут можем настроить инкапсуляцию
//А если простыми словами тут происходит разделенние запросов от контроллера к сервису
@Service
public class InMemoryStudentServiceImpl implements StudentService {

    private final InMemoryStudentRepository studentRepository;

    public InMemoryStudentServiceImpl(InMemoryStudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<StudentModel> findAllStudent() {
        return studentRepository.findAllStudents();
    }

    @Override
    public StudentModel findStudentById(int id) {
        return studentRepository.findStudentById(id);
    }

    @Override
    public StudentModel addStudent(StudentModel student) {
        return studentRepository.addStudent(student);
    }

    @Override
    public StudentModel updateStudent(StudentModel student) {
        return studentRepository.updateStudent(student);
    }

    @Override
    public void deleteStudent(int id) {
        studentRepository.deleteStudent(id);
    }

    @Override
    public Page<StudentModel> findAll(Pageable pageable) {
        List<StudentModel> allStudents = studentRepository.findAllStudents();
        return createPage(allStudents, pageable);
    }

    @Override
    public void deleteStudents(List<Integer> ids) {
        for (Integer id : ids) {
            studentRepository.deleteStudent(id);
        }
    }

    @Override
    public List<StudentModel> searchByName(String name) {
        return studentRepository.findAllStudents().stream()
                .filter(student -> student.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<StudentModel> searchByLastName(String lastName) {
        return studentRepository.findAllStudents().stream()
                .filter(student -> student.getLastName().toLowerCase().contains(lastName.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<StudentModel> searchByFirstName(String firstName) {
        return studentRepository.findAllStudents().stream()
                .filter(student -> student.getFirstName().toLowerCase().contains(firstName.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<StudentModel> filterByNameAndLastName(String name, String lastName) {
        return studentRepository.findAllStudents().stream()
                .filter(student -> student.getName().toLowerCase().contains(name.toLowerCase()) &&
                                 student.getLastName().toLowerCase().contains(lastName.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<StudentModel> findAllActive() {
        return studentRepository.findAllStudents().stream()
                .filter(StudentModel::isActive)
                .collect(Collectors.toList());
    }

    @Override
    public Page<StudentModel> findAllActive(Pageable pageable) {
        List<StudentModel> activeStudents = findAllActive();
        return createPage(activeStudents, pageable);
    }

    @Override
    public void softDeleteStudent(int id) {
        StudentModel student = studentRepository.findStudentById(id);
        if (student != null) {
            student.setActive(false);
            studentRepository.updateStudent(student);
        }
    }

    @Override
    public void softDeleteStudents(List<Integer> ids) {
        for (Integer id : ids) {
            softDeleteStudent(id);
        }
    }

    @Override
    public void restoreStudent(int id) {
        StudentModel student = studentRepository.findStudentById(id);
        if (student != null) {
            student.setActive(true);
            studentRepository.updateStudent(student);
        }
    }

    @Override
    public void restoreStudents(List<Integer> ids) {
        for (Integer id : ids) {
            restoreStudent(id);
        }
    }

    @Override
    public Page<StudentModel> searchAndFilter(String search, String nameFilter, String lastNameFilter, Pageable pageable) {
        List<StudentModel> allStudents = studentRepository.findAllStudents();
        
        List<StudentModel> filteredStudents = allStudents.stream()
                .filter(student -> {
                    boolean matchesSearch = true;
                    boolean matchesNameFilter = true;
                    boolean matchesLastNameFilter = true;
                    
                    if (search != null && !search.trim().isEmpty()) {
                        String searchLower = search.toLowerCase();
                        matchesSearch = student.getName().toLowerCase().contains(searchLower) ||
                                       student.getLastName().toLowerCase().contains(searchLower) ||
                                       student.getFirstName().toLowerCase().contains(searchLower);
                    }
                    
                    if (nameFilter != null && !nameFilter.trim().isEmpty()) {
                        matchesNameFilter = student.getName().toLowerCase().contains(nameFilter.toLowerCase());
                    }
                    
                    if (lastNameFilter != null && !lastNameFilter.trim().isEmpty()) {
                        matchesLastNameFilter = student.getLastName().toLowerCase().contains(lastNameFilter.toLowerCase());
                    }
                    
                    return matchesSearch && matchesNameFilter && matchesLastNameFilter;
                })
                .collect(Collectors.toList());
        
        return createPage(filteredStudents, pageable);
    }

    private Page<StudentModel> createPage(List<StudentModel> students, Pageable pageable) {
        int start = pageable.getPage() * pageable.getSize();
        int end = Math.min(start + pageable.getSize(), students.size());
        
        List<StudentModel> pageContent = students.subList(start, end);
        int totalPages = (int) Math.ceil((double) students.size() / pageable.getSize());
        
        return new Page<>(pageContent, pageable.getPage(), totalPages, students.size(), pageable.getSize());
    }
}
