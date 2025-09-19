package com.mpt.journal.service;

import com.mpt.journal.model.CourseModel;
import com.mpt.journal.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import com.mpt.journal.util.Page;
import com.mpt.journal.util.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InMemoryCourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Override
    public List<CourseModel> findAll() {
        return courseRepository.findAll();
    }

    @Override
    public Page<CourseModel> findAll(Pageable pageable) {
        return courseRepository.findAll(pageable);
    }

    @Override
    public CourseModel findById(int id) {
        return courseRepository.findById(id).orElse(null);
    }

    @Override
    public CourseModel save(CourseModel course) {
        return courseRepository.save(course);
    }

    @Override
    public void deleteById(int id) {
        courseRepository.deleteById(id);
    }

    @Override
    public void deleteByIds(List<Integer> ids) {
        courseRepository.deleteByIds(ids);
    }

    @Override
    public List<CourseModel> searchByName(String name) {
        return courseRepository.findByNameContaining(name);
    }

    @Override
    public List<CourseModel> searchByDepartment(String department) {
        return courseRepository.findByDepartment(department);
    }

    @Override
    public List<CourseModel> searchByLevel(String level) {
        return courseRepository.findByLevel(level);
    }

    @Override
    public List<CourseModel> searchByCredits(int credits) {
        return courseRepository.findByCredits(credits);
    }

    @Override
    public List<CourseModel> filterByDepartmentAndLevelAndCredits(String department, String level, int credits) {
        return courseRepository.findByDepartmentAndLevelAndCredits(department, level, credits);
    }

    @Override
    public List<CourseModel> filterByNameAndDepartmentAndLevel(String name, String department, String level) {
        return courseRepository.findByNameContainingAndDepartmentAndLevel(name, department, level);
    }

    @Override
    public List<CourseModel> findAllActive() {
        return courseRepository.findAllActive();
    }

    @Override
    public Page<CourseModel> findAllActive(Pageable pageable) {
        return courseRepository.findAllActive(pageable);
    }

    @Override
    public void softDeleteById(int id) {
        courseRepository.softDeleteById(id);
    }

    @Override
    public void softDeleteByIds(List<Integer> ids) {
        courseRepository.softDeleteByIds(ids);
    }

    @Override
    public void restoreById(int id) {
        courseRepository.restoreById(id);
    }

    @Override
    public void restoreByIds(List<Integer> ids) {
        courseRepository.restoreByIds(ids);
    }

    @Override
    public Page<CourseModel> searchAndFilter(String searchTerm, String department, String level, 
                                            Integer minCredits, Integer maxCredits, Pageable pageable) {
        List<CourseModel> allCourses = courseRepository.findAll();
        
        List<CourseModel> filteredCourses = allCourses.stream()
                .filter(course -> {
                    // Поиск по названию или описанию
                    if (searchTerm != null && !searchTerm.trim().isEmpty()) {
                        boolean matchesSearch = course.getName().toLowerCase().contains(searchTerm.toLowerCase()) ||
                                course.getDescription().toLowerCase().contains(searchTerm.toLowerCase());
                        if (!matchesSearch) return false;
                    }
                    
                    // Фильтр по факультету
                    if (department != null && !department.trim().isEmpty()) {
                        if (!course.getDepartment().equalsIgnoreCase(department)) return false;
                    }
                    
                    // Фильтр по уровню
                    if (level != null && !level.trim().isEmpty()) {
                        if (!course.getLevel().equalsIgnoreCase(level)) return false;
                    }
                    
                    // Фильтр по кредитам
                    if (minCredits != null && course.getCredits() < minCredits) return false;
                    if (maxCredits != null && course.getCredits() > maxCredits) return false;
                    
                    return true;
                })
                .collect(Collectors.toList());
        
        // Применяем пагинацию
        int start = pageable.getOffset();
        int end = Math.min((start + pageable.getSize()), filteredCourses.size());
        List<CourseModel> pageContent = filteredCourses.subList(start, end);
        
        return new Page<>(pageContent, pageable.getPage(), (int) Math.ceil((double) filteredCourses.size() / pageable.getSize()), filteredCourses.size(), pageable.getSize());
    }
}
