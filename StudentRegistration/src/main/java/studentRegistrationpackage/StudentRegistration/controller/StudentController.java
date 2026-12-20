
package studentRegistrationpackage.StudentRegistration.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import studentRegistrationpackage.StudentRegistration.entity.Student;
import studentRegistrationpackage.StudentRegistration.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    StudentService service;

    @PostMapping("/register")
    public ResponseEntity<?> registerStudent(@RequestBody Student student) {

        try {
            Student result = service.registerStudent(student);

            return ResponseEntity.ok(result);

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
