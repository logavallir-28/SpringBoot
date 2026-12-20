
package studentRegistrationpackage.StudentRegistration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import studentRegistrationpackage.StudentRegistration.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    boolean existsByStudentEmail(String studentEmail);

}

