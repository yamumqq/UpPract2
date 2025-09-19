package com.mpt.journal.service;

import com.mpt.journal.model.StudentModel;
import com.mpt.journal.util.Page;
import com.mpt.journal.util.Pageable;

import java.util.List;

public interface StudentService {
    // Основные CRUD операции
    List<StudentModel> findAllStudent();
    Page<StudentModel> findAll(Pageable pageable);
    StudentModel findStudentById(int id);
    StudentModel addStudent(StudentModel student);
    StudentModel updateStudent(StudentModel student);
    void deleteStudent(int id);
    void deleteStudents(List<Integer> ids);
    
    // Поиск по параметрам
    List<StudentModel> searchByName(String name);
    List<StudentModel> searchByLastName(String lastName);
    List<StudentModel> searchByFirstName(String firstName);
    
    // Фильтрация
    List<StudentModel> filterByNameAndLastName(String name, String lastName);
    
    // Логическое удаление
    List<StudentModel> findAllActive();
    Page<StudentModel> findAllActive(Pageable pageable);
    void softDeleteStudent(int id);
    void softDeleteStudents(List<Integer> ids);
    
    // Восстановление
    void restoreStudent(int id);
    void restoreStudents(List<Integer> ids);
    
    // Комбинированный поиск и фильтрация
    Page<StudentModel> searchAndFilter(String search, String nameFilter, String lastNameFilter, Pageable pageable);
}
