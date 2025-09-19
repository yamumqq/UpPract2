package com.mpt.journal.repository;

import com.mpt.journal.model.TeacherModel;
import com.mpt.journal.util.Page;
import com.mpt.journal.util.Pageable;

import java.util.List;
import java.util.Optional;

public interface TeacherRepository {
    List<TeacherModel> findAll();
    Page<TeacherModel> findAll(Pageable pageable);
    Optional<TeacherModel> findById(int id);
    TeacherModel save(TeacherModel teacher);
    void deleteById(int id);
    void deleteByIds(List<Integer> ids);
    
    // Поиск по параметрам (кроме id)
    List<TeacherModel> findByFirstNameContaining(String firstName);
    List<TeacherModel> findByLastNameContaining(String lastName);
    List<TeacherModel> findByEmailContaining(String email);
    List<TeacherModel> findByDepartment(String department);
    List<TeacherModel> findByPosition(String position);
    List<TeacherModel> findByDegree(String degree);
    
    // Фильтрация по 3 критериям
    List<TeacherModel> findByDepartmentAndPositionAndDegree(String department, String position, String degree);
    List<TeacherModel> findByDepartmentAndPositionAndExperienceYears(String department, String position, int experienceYears);
    List<TeacherModel> findByFirstNameContainingAndDepartmentAndPosition(String firstName, String department, String position);
    
    // Логическое удаление
    List<TeacherModel> findAllActive();
    Page<TeacherModel> findAllActive(Pageable pageable);
    void softDeleteById(int id);
    void softDeleteByIds(List<Integer> ids);
    
    // Восстановление
    void restoreById(int id);
    void restoreByIds(List<Integer> ids);
}
