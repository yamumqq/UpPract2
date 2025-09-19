package com.mpt.journal.repository;

import com.mpt.journal.model.CourseModel;
import com.mpt.journal.util.Page;
import com.mpt.journal.util.Pageable;

import java.util.List;
import java.util.Optional;

public interface CourseRepository {
    List<CourseModel> findAll();
    Page<CourseModel> findAll(Pageable pageable);
    Optional<CourseModel> findById(int id);
    CourseModel save(CourseModel course);
    void deleteById(int id);
    void deleteByIds(List<Integer> ids);
    
    // Поиск по параметрам (кроме id)
    List<CourseModel> findByNameContaining(String name);
    List<CourseModel> findByDepartment(String department);
    List<CourseModel> findByLevel(String level);
    List<CourseModel> findByCredits(int credits);
    
    // Фильтрация по 3 критериям
    List<CourseModel> findByDepartmentAndLevelAndCredits(String department, String level, int credits);
    List<CourseModel> findByNameContainingAndDepartmentAndLevel(String name, String department, String level);
    
    // Логическое удаление
    List<CourseModel> findAllActive();
    Page<CourseModel> findAllActive(Pageable pageable);
    void softDeleteById(int id);
    void softDeleteByIds(List<Integer> ids);
    
    // Восстановление
    void restoreById(int id);
    void restoreByIds(List<Integer> ids);
}
