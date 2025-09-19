package com.mpt.journal.repository;

import com.mpt.journal.model.CourseModel;
import com.mpt.journal.util.Page;
import com.mpt.journal.util.Pageable;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Repository
public class InMemoryCourseRepository implements CourseRepository {
    private final Map<Integer, CourseModel> courses = new HashMap<>();
    private int nextId = 1;

    public InMemoryCourseRepository() {
        // Добавляем тестовые данные
        initializeTestData();
    }

    private void initializeTestData() {
        save(new CourseModel(nextId++, "Математический анализ", "Основы математического анализа", 
                "Математический факультет", 6, "Bachelor", 
                LocalDate.of(2024, 9, 1), LocalDate.of(2024, 12, 31)));
        save(new CourseModel(nextId++, "Линейная алгебра", "Векторные пространства и линейные операторы", 
                "Математический факультет", 4, "Bachelor", 
                LocalDate.of(2024, 9, 1), LocalDate.of(2024, 12, 31)));
        save(new CourseModel(nextId++, "Машинное обучение", "Алгоритмы и методы машинного обучения", 
                "Факультет информатики", 5, "Master", 
                LocalDate.of(2024, 9, 1), LocalDate.of(2024, 12, 31)));
        save(new CourseModel(nextId++, "Базы данных", "Проектирование и управление базами данных", 
                "Факультет информатики", 4, "Bachelor", 
                LocalDate.of(2024, 9, 1), LocalDate.of(2024, 12, 31)));
        save(new CourseModel(nextId++, "Философия науки", "Методология научного познания", 
                "Философский факультет", 3, "Master", 
                LocalDate.of(2024, 9, 1), LocalDate.of(2024, 12, 31)));
    }

    @Override
    public List<CourseModel> findAll() {
        return new ArrayList<>(courses.values());
    }

    @Override
    public Page<CourseModel> findAll(Pageable pageable) {
        List<CourseModel> allCourses = new ArrayList<>(courses.values());
        int start = pageable.getOffset();
        int end = Math.min((start + pageable.getSize()), allCourses.size());
        List<CourseModel> pageContent = allCourses.subList(start, end);
        return new Page<>(pageContent, pageable.getPage(), (int) Math.ceil((double) allCourses.size() / pageable.getSize()), allCourses.size(), pageable.getSize());
    }

    @Override
    public Optional<CourseModel> findById(int id) {
        return Optional.ofNullable(courses.get(id));
    }

    @Override
    public CourseModel save(CourseModel course) {
        if (course.getId() == 0) {
            course.setId(nextId++);
        }
        course.setUpdatedAt(LocalDate.now());
        courses.put(course.getId(), course);
        return course;
    }

    @Override
    public void deleteById(int id) {
        courses.remove(id);
    }

    @Override
    public void deleteByIds(List<Integer> ids) {
        ids.forEach(courses::remove);
    }

    @Override
    public List<CourseModel> findByNameContaining(String name) {
        return courses.values().stream()
                .filter(course -> course.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<CourseModel> findByDepartment(String department) {
        return courses.values().stream()
                .filter(course -> course.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    @Override
    public List<CourseModel> findByLevel(String level) {
        return courses.values().stream()
                .filter(course -> course.getLevel().equalsIgnoreCase(level))
                .collect(Collectors.toList());
    }

    @Override
    public List<CourseModel> findByCredits(int credits) {
        return courses.values().stream()
                .filter(course -> course.getCredits() == credits)
                .collect(Collectors.toList());
    }

    @Override
    public List<CourseModel> findByDepartmentAndLevelAndCredits(String department, String level, int credits) {
        return courses.values().stream()
                .filter(course -> course.getDepartment().equalsIgnoreCase(department) &&
                        course.getLevel().equalsIgnoreCase(level) &&
                        course.getCredits() == credits)
                .collect(Collectors.toList());
    }

    @Override
    public List<CourseModel> findByNameContainingAndDepartmentAndLevel(String name, String department, String level) {
        return courses.values().stream()
                .filter(course -> course.getName().toLowerCase().contains(name.toLowerCase()) &&
                        course.getDepartment().equalsIgnoreCase(department) &&
                        course.getLevel().equalsIgnoreCase(level))
                .collect(Collectors.toList());
    }

    @Override
    public List<CourseModel> findAllActive() {
        return courses.values().stream()
                .filter(CourseModel::isActive)
                .collect(Collectors.toList());
    }

    @Override
    public Page<CourseModel> findAllActive(Pageable pageable) {
        List<CourseModel> activeCourses = findAllActive();
        int start = pageable.getOffset();
        int end = Math.min((start + pageable.getSize()), activeCourses.size());
        List<CourseModel> pageContent = activeCourses.subList(start, end);
        return new Page<>(pageContent, pageable.getPage(), (int) Math.ceil((double) activeCourses.size() / pageable.getSize()), activeCourses.size(), pageable.getSize());
    }

    @Override
    public void softDeleteById(int id) {
        CourseModel course = courses.get(id);
        if (course != null) {
            course.setActive(false);
            course.setUpdatedAt(LocalDate.now());
        }
    }

    @Override
    public void softDeleteByIds(List<Integer> ids) {
        ids.forEach(this::softDeleteById);
    }

    @Override
    public void restoreById(int id) {
        CourseModel course = courses.get(id);
        if (course != null) {
            course.setActive(true);
            course.setUpdatedAt(LocalDate.now());
        }
    }

    @Override
    public void restoreByIds(List<Integer> ids) {
        ids.forEach(this::restoreById);
    }
}
