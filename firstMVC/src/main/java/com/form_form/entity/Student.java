package com.form_form.entity;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class Student {

    @NotBlank(message = "Sid is required")
    private String id;

    @NotBlank(message = "Name shouldnot be blank")
    @Size(min = 3,max = 10, message = "Enter valid Name")
    private String name;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public Student() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

//RA