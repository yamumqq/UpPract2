package com.mpt.journal.entity;

import com.mpt.journal.model.CourseModel;

public class CourseEntity extends CourseModel {

    public CourseEntity() {
        super();
    }

    public CourseEntity(int id, String name, String description, String department, 
                       int credits, String level, java.time.LocalDate startDate, 
                       java.time.LocalDate endDate) {
        super(id, name, description, department, credits, level, startDate, endDate);
    }
}

