package com.mpt.journal.entity;

import com.mpt.journal.model.TeacherModel;

public class TeacherEntity extends TeacherModel {

    public TeacherEntity() {
        super();
    }

    public TeacherEntity(int id, String firstName, String lastName, String middleName, 
                        String email, String phone, String department, String position, 
                        String degree, int experienceYears, java.time.LocalDate hireDate) {
        super(id, firstName, lastName, middleName, email, phone, department, position, 
              degree, experienceYears, hireDate);
    }
}

