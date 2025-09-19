package com.mpt.journal.service;

import com.mpt.journal.model.TeacherModel;
import com.mpt.journal.util.Page;
import com.mpt.journal.util.Pageable;

import java.util.List;

public interface TeacherService {
    // Основные CRUD операции
    List<TeacherModel> findAll();
    Page<TeacherModel> findAll(Pageable pageable);
    TeacherModel findById(int id);
    TeacherModel save(TeacherModel teacher);
    void deleteById(int id);
    void deleteByIds(List<Integer> ids);
    
    // Поиск по параметрам
    List<TeacherModel> searchByFirstName(String firstName);
    List<TeacherModel> searchByLastName(String lastName);
    List<TeacherModel> searchByEmail(String email);
    List<TeacherModel> searchByDepartment(String department);
    List<TeacherModel> searchByPosition(String position);
    List<TeacherModel> searchByDegree(String degree);
    
    // Фильтрация по 3 критериям
    List<TeacherModel> filterByDepartmentAndPositionAndDegree(String department, String position, String degree);
    List<TeacherModel> filterByDepartmentAndPositionAndExperienceYears(String department, String position, int experienceYears);
    List<TeacherModel> filterByFirstNameAndDepartmentAndPosition(String firstName, String department, String position);
    
    // Логическое удаление
    List<TeacherModel> findAllActive();
    Page<TeacherModel> findAllActive(Pageable pageable);
    void softDeleteById(int id);
    void softDeleteByIds(List<Integer> ids);
    
    // Восстановление
    void restoreById(int id);
    void restoreByIds(List<Integer> ids);
    
    // Комбинированный поиск и фильтрация
    Page<TeacherModel> searchAndFilter(String searchTerm, String department, String position, 
                                      String degree, Integer minExperience, Integer maxExperience, Pageable pageable);
}
