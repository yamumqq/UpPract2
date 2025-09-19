package com.mpt.journal.service;

import com.mpt.journal.model.CourseModel;
import com.mpt.journal.util.Page;
import com.mpt.journal.util.Pageable;

import java.util.List;

public interface CourseService {
    // Основные CRUD операции
    List<CourseModel> findAll();
    Page<CourseModel> findAll(Pageable pageable);
    CourseModel findById(int id);
    CourseModel save(CourseModel course);
    void deleteById(int id);
    void deleteByIds(List<Integer> ids);
    
    // Поиск по параметрам
    List<CourseModel> searchByName(String name);
    List<CourseModel> searchByDepartment(String department);
    List<CourseModel> searchByLevel(String level);
    List<CourseModel> searchByCredits(int credits);
    
    // Фильтрация по 3 критериям
    List<CourseModel> filterByDepartmentAndLevelAndCredits(String department, String level, int credits);
    List<CourseModel> filterByNameAndDepartmentAndLevel(String name, String department, String level);
    
    // Логическое удаление
    List<CourseModel> findAllActive();
    Page<CourseModel> findAllActive(Pageable pageable);
    void softDeleteById(int id);
    void softDeleteByIds(List<Integer> ids);
    
    // Восстановление
    void restoreById(int id);
    void restoreByIds(List<Integer> ids);
    
    // Комбинированный поиск и фильтрация
    Page<CourseModel> searchAndFilter(String searchTerm, String department, String level, 
                                     Integer minCredits, Integer maxCredits, Pageable pageable);
}
