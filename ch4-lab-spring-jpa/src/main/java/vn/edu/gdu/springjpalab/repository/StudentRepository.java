package vn.edu.gdu.springjpalab.repository;

import vn.edu.gdu.springjpalab.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}