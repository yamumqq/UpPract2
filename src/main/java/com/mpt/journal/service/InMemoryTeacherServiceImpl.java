package com.mpt.journal.service;

import com.mpt.journal.model.TeacherModel;
import com.mpt.journal.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import com.mpt.journal.util.Page;
import com.mpt.journal.util.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InMemoryTeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    @Override
    public List<TeacherModel> findAll() {
        return teacherRepository.findAll();
    }

    @Override
    public Page<TeacherModel> findAll(Pageable pageable) {
        return teacherRepository.findAll(pageable);
    }

    @Override
    public TeacherModel findById(int id) {
        return teacherRepository.findById(id).orElse(null);
    }

    @Override
    public TeacherModel save(TeacherModel teacher) {
        return teacherRepository.save(teacher);
    }

    @Override
    public void deleteById(int id) {
        teacherRepository.deleteById(id);
    }

    @Override
    public void deleteByIds(List<Integer> ids) {
        teacherRepository.deleteByIds(ids);
    }

    @Override
    public List<TeacherModel> searchByFirstName(String firstName) {
        return teacherRepository.findByFirstNameContaining(firstName);
    }

    @Override
    public List<TeacherModel> searchByLastName(String lastName) {
        return teacherRepository.findByLastNameContaining(lastName);
    }

    @Override
    public List<TeacherModel> searchByEmail(String email) {
        return teacherRepository.findByEmailContaining(email);
    }

    @Override
    public List<TeacherModel> searchByDepartment(String department) {
        return teacherRepository.findByDepartment(department);
    }

    @Override
    public List<TeacherModel> searchByPosition(String position) {
        return teacherRepository.findByPosition(position);
    }

    @Override
    public List<TeacherModel> searchByDegree(String degree) {
        return teacherRepository.findByDegree(degree);
    }

    @Override
    public List<TeacherModel> filterByDepartmentAndPositionAndDegree(String department, String position, String degree) {
        return teacherRepository.findByDepartmentAndPositionAndDegree(department, position, degree);
    }

    @Override
    public List<TeacherModel> filterByDepartmentAndPositionAndExperienceYears(String department, String position, int experienceYears) {
        return teacherRepository.findByDepartmentAndPositionAndExperienceYears(department, position, experienceYears);
    }

    @Override
    public List<TeacherModel> filterByFirstNameAndDepartmentAndPosition(String firstName, String department, String position) {
        return teacherRepository.findByFirstNameContainingAndDepartmentAndPosition(firstName, department, position);
    }

    @Override
    public List<TeacherModel> findAllActive() {
        return teacherRepository.findAllActive();
    }

    @Override
    public Page<TeacherModel> findAllActive(Pageable pageable) {
        return teacherRepository.findAllActive(pageable);
    }

    @Override
    public void softDeleteById(int id) {
        teacherRepository.softDeleteById(id);
    }

    @Override
    public void softDeleteByIds(List<Integer> ids) {
        teacherRepository.softDeleteByIds(ids);
    }

    @Override
    public void restoreById(int id) {
        teacherRepository.restoreById(id);
    }

    @Override
    public void restoreByIds(List<Integer> ids) {
        teacherRepository.restoreByIds(ids);
    }

    @Override
    public Page<TeacherModel> searchAndFilter(String searchTerm, String department, String position, 
                                             String degree, Integer minExperience, Integer maxExperience, Pageable pageable) {
        List<TeacherModel> allTeachers = teacherRepository.findAll();
        
        List<TeacherModel> filteredTeachers = allTeachers.stream()
                .filter(teacher -> {
                    // Поиск по имени, фамилии или email
                    if (searchTerm != null && !searchTerm.trim().isEmpty()) {
                        boolean matchesSearch = teacher.getFirstName().toLowerCase().contains(searchTerm.toLowerCase()) ||
                                teacher.getLastName().toLowerCase().contains(searchTerm.toLowerCase()) ||
                                teacher.getEmail().toLowerCase().contains(searchTerm.toLowerCase());
                        if (!matchesSearch) return false;
                    }
                    
                    // Фильтр по факультету
                    if (department != null && !department.trim().isEmpty()) {
                        if (!teacher.getDepartment().equalsIgnoreCase(department)) return false;
                    }
                    
                    // Фильтр по должности
                    if (position != null && !position.trim().isEmpty()) {
                        if (!teacher.getPosition().equalsIgnoreCase(position)) return false;
                    }
                    
                    // Фильтр по степени
                    if (degree != null && !degree.trim().isEmpty()) {
                        if (!teacher.getDegree().equalsIgnoreCase(degree)) return false;
                    }
                    
                    // Фильтр по опыту работы
                    if (minExperience != null && teacher.getExperienceYears() < minExperience) return false;
                    if (maxExperience != null && teacher.getExperienceYears() > maxExperience) return false;
                    
                    return true;
                })
                .collect(Collectors.toList());
        
        // Применяем пагинацию
        int start = pageable.getOffset();
        int end = Math.min((start + pageable.getSize()), filteredTeachers.size());
        List<TeacherModel> pageContent = filteredTeachers.subList(start, end);
        
        return new Page<>(pageContent, pageable.getPage(), (int) Math.ceil((double) filteredTeachers.size() / pageable.getSize()), filteredTeachers.size(), pageable.getSize());
    }
}
