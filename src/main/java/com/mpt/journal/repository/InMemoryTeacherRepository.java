package com.mpt.journal.repository;

import com.mpt.journal.model.TeacherModel;
import com.mpt.journal.util.Page;
import com.mpt.journal.util.Pageable;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Repository
public class InMemoryTeacherRepository implements TeacherRepository {
    private final Map<Integer, TeacherModel> teachers = new HashMap<>();
    private int nextId = 1;

    public InMemoryTeacherRepository() {
        // Добавляем тестовые данные
        initializeTestData();
    }

    private void initializeTestData() {
        save(new TeacherModel(nextId++, "Иван", "Петров", "Сергеевич", 
                "petrov@university.edu", "+7-123-456-7890", "Математический факультет", 
                "Professor", "PhD", 15, LocalDate.of(2010, 9, 1)));
        save(new TeacherModel(nextId++, "Мария", "Сидорова", "Александровна", 
                "sidorova@university.edu", "+7-123-456-7891", "Факультет информатики", 
                "Associate Professor", "PhD", 10, LocalDate.of(2015, 9, 1)));
        save(new TeacherModel(nextId++, "Алексей", "Козлов", "Владимирович", 
                "kozlov@university.edu", "+7-123-456-7892", "Факультет информатики", 
                "Assistant Professor", "Master", 5, LocalDate.of(2020, 9, 1)));
        save(new TeacherModel(nextId++, "Елена", "Морозова", "Дмитриевна", 
                "morozova@university.edu", "+7-123-456-7893", "Философский факультет", 
                "Lecturer", "PhD", 8, LocalDate.of(2017, 9, 1)));
        save(new TeacherModel(nextId++, "Дмитрий", "Волков", "Игоревич", 
                "volkov@university.edu", "+7-123-456-7894", "Математический факультет", 
                "Professor", "PhD", 20, LocalDate.of(2005, 9, 1)));
    }

    @Override
    public List<TeacherModel> findAll() {
        return new ArrayList<>(teachers.values());
    }

    @Override
    public Page<TeacherModel> findAll(Pageable pageable) {
        List<TeacherModel> allTeachers = new ArrayList<>(teachers.values());
        int start = pageable.getOffset();
        int end = Math.min((start + pageable.getSize()), allTeachers.size());
        List<TeacherModel> pageContent = allTeachers.subList(start, end);
        return new Page<>(pageContent, pageable.getPage(), (int) Math.ceil((double) allTeachers.size() / pageable.getSize()), allTeachers.size(), pageable.getSize());
    }

    @Override
    public Optional<TeacherModel> findById(int id) {
        return Optional.ofNullable(teachers.get(id));
    }

    @Override
    public TeacherModel save(TeacherModel teacher) {
        if (teacher.getId() == 0) {
            teacher.setId(nextId++);
        }
        teacher.setUpdatedAt(LocalDate.now());
        teachers.put(teacher.getId(), teacher);
        return teacher;
    }

    @Override
    public void deleteById(int id) {
        teachers.remove(id);
    }

    @Override
    public void deleteByIds(List<Integer> ids) {
        ids.forEach(teachers::remove);
    }

    @Override
    public List<TeacherModel> findByFirstNameContaining(String firstName) {
        return teachers.values().stream()
                .filter(teacher -> teacher.getFirstName().toLowerCase().contains(firstName.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<TeacherModel> findByLastNameContaining(String lastName) {
        return teachers.values().stream()
                .filter(teacher -> teacher.getLastName().toLowerCase().contains(lastName.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<TeacherModel> findByEmailContaining(String email) {
        return teachers.values().stream()
                .filter(teacher -> teacher.getEmail().toLowerCase().contains(email.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<TeacherModel> findByDepartment(String department) {
        return teachers.values().stream()
                .filter(teacher -> teacher.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    @Override
    public List<TeacherModel> findByPosition(String position) {
        return teachers.values().stream()
                .filter(teacher -> teacher.getPosition().equalsIgnoreCase(position))
                .collect(Collectors.toList());
    }

    @Override
    public List<TeacherModel> findByDegree(String degree) {
        return teachers.values().stream()
                .filter(teacher -> teacher.getDegree().equalsIgnoreCase(degree))
                .collect(Collectors.toList());
    }

    @Override
    public List<TeacherModel> findByDepartmentAndPositionAndDegree(String department, String position, String degree) {
        return teachers.values().stream()
                .filter(teacher -> teacher.getDepartment().equalsIgnoreCase(department) &&
                        teacher.getPosition().equalsIgnoreCase(position) &&
                        teacher.getDegree().equalsIgnoreCase(degree))
                .collect(Collectors.toList());
    }

    @Override
    public List<TeacherModel> findByDepartmentAndPositionAndExperienceYears(String department, String position, int experienceYears) {
        return teachers.values().stream()
                .filter(teacher -> teacher.getDepartment().equalsIgnoreCase(department) &&
                        teacher.getPosition().equalsIgnoreCase(position) &&
                        teacher.getExperienceYears() >= experienceYears)
                .collect(Collectors.toList());
    }

    @Override
    public List<TeacherModel> findByFirstNameContainingAndDepartmentAndPosition(String firstName, String department, String position) {
        return teachers.values().stream()
                .filter(teacher -> teacher.getFirstName().toLowerCase().contains(firstName.toLowerCase()) &&
                        teacher.getDepartment().equalsIgnoreCase(department) &&
                        teacher.getPosition().equalsIgnoreCase(position))
                .collect(Collectors.toList());
    }

    @Override
    public List<TeacherModel> findAllActive() {
        return teachers.values().stream()
                .filter(TeacherModel::isActive)
                .collect(Collectors.toList());
    }

    @Override
    public Page<TeacherModel> findAllActive(Pageable pageable) {
        List<TeacherModel> activeTeachers = findAllActive();
        int start = pageable.getOffset();
        int end = Math.min((start + pageable.getSize()), activeTeachers.size());
        List<TeacherModel> pageContent = activeTeachers.subList(start, end);
        return new Page<>(pageContent, pageable.getPage(), (int) Math.ceil((double) activeTeachers.size() / pageable.getSize()), activeTeachers.size(), pageable.getSize());
    }

    @Override
    public void softDeleteById(int id) {
        TeacherModel teacher = teachers.get(id);
        if (teacher != null) {
            teacher.setActive(false);
            teacher.setUpdatedAt(LocalDate.now());
        }
    }

    @Override
    public void softDeleteByIds(List<Integer> ids) {
        ids.forEach(this::softDeleteById);
    }

    @Override
    public void restoreById(int id) {
        TeacherModel teacher = teachers.get(id);
        if (teacher != null) {
            teacher.setActive(true);
            teacher.setUpdatedAt(LocalDate.now());
        }
    }

    @Override
    public void restoreByIds(List<Integer> ids) {
        ids.forEach(this::restoreById);
    }
}
