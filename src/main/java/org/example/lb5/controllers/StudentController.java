package org.example.lb5.controllers;

import org.example.lb5.models.Student;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
import java.util.List;
import java.util.Calendar;

@RestController
public class StudentController {
    @Autowired
    private ResourceLoader resourceLoader;

    @Autowired
    private ObjectMapper objectMapper;

    @GetMapping(value = "/students", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Student> getList() throws Exception {
        Resource resource = resourceLoader.getResource("classpath:data/students.json");
        try (InputStream is = resource.getInputStream()) {
            return objectMapper.readValue(is, new TypeReference<List<Student>>() {});
        }
    }

    @GetMapping(value = "/student/test", produces = MediaType.APPLICATION_JSON_VALUE)
    public Student getTestStudent() {
        Student student = new Student();
        student.setId(1);
        student.setName("name");
        Calendar c = Calendar.getInstance();
        c.set(Calendar.YEAR, 1994);
        c.set(Calendar.MONTH, Calendar.APRIL);
        c.set(Calendar.DAY_OF_MONTH, 5);
        student.setBirthdate(c.getTime());
        return student;
    }
}
