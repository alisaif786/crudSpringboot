package in.strikes.crudSpringbootDemo.repository;

import in.strikes.crudSpringbootDemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;


public interface StudentRepository extends JpaRepository<Student,Long> {


}
