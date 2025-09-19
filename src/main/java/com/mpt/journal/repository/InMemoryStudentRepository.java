package com.mpt.journal.repository;

import com.mpt.journal.model.StudentModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

@Repository

//Репозиторий отвечает за хранение и управление данными студентов в памяти. Он предоставляет методы для выполнения операций(обычные CRUD действия с данными)
public class InMemoryStudentRepository {
    private List<StudentModel> students = new ArrayList<>();
    private AtomicInteger idCounter = new AtomicInteger(1); // Генерация уникального ID

    // Конструктор для инициализации тестовыми данными
    public InMemoryStudentRepository() {
        initializeTestData();
    }

    private void initializeTestData() {
        // Добавляем тестовых студентов
        addStudent(new StudentModel(0, "Александр", "Иванов", "Петрович", "Александрович"));
        addStudent(new StudentModel(0, "Мария", "Петрова", "Сергеевна", "Мариевна"));
        addStudent(new StudentModel(0, "Дмитрий", "Сидоров", "Андреевич", "Дмитриевич"));
        addStudent(new StudentModel(0, "Анна", "Козлова", "Владимировна", "Анновна"));
        addStudent(new StudentModel(0, "Сергей", "Новиков", "Игоревич", "Сергеевич"));
        addStudent(new StudentModel(0, "Елена", "Морозова", "Дмитриевна", "Еленовна"));
        addStudent(new StudentModel(0, "Андрей", "Волков", "Сергеевич", "Андреевич"));
        addStudent(new StudentModel(0, "Ольга", "Лебедева", "Александровна", "Ольговна"));
        addStudent(new StudentModel(0, "Иван", "Соколов", "Петрович", "Иванович"));
        addStudent(new StudentModel(0, "Татьяна", "Попова", "Игоревна", "Татьяновна"));
        addStudent(new StudentModel(0, "Михаил", "Федоров", "Александрович", "Михайлович"));
        addStudent(new StudentModel(0, "Наталья", "Васильева", "Сергеевна", "Натальевна"));
        addStudent(new StudentModel(0, "Владимир", "Смирнов", "Дмитриевич", "Владимирович"));
        addStudent(new StudentModel(0, "Екатерина", "Кузнецова", "Андреевна", "Екатериновна"));
        addStudent(new StudentModel(0, "Алексей", "Петров", "Игоревич", "Алексеевич"));
    }

    public StudentModel addStudent(StudentModel student) {
        student.setId(idCounter.getAndIncrement()); // Установка уникального ID
        students.add(student);
        return student;
    }

    public StudentModel updateStudent(StudentModel student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == student.getId()) {
                students.set(i, student);
                return student;
            }
        }
        return null; // Студент не найден
    }

    public void deleteStudent(int id) {
        students.removeIf(student -> student.getId() == id);
    }

    public List<StudentModel> findAllStudents() {
        return new ArrayList<>(students);
    }

    public StudentModel findStudentById(int id) {
        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
