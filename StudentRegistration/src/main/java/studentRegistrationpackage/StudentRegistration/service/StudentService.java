
package studentRegistrationpackage.StudentRegistration.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import studentRegistrationpackage.StudentRegistration.entity.Student;
import studentRegistrationpackage.StudentRegistration.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    StudentRepository repo;

    public Student registerStudent(Student student) {

        if (repo.existsByStudentEmail(student.getStudentEmail())) {
            throw new RuntimeException("Email already registered");
        }

        return repo.save(student);
    }
}
