package in.strikes.crudSpringbootDemo.repository;

import in.strikes.crudSpringbootDemo.entity.Student;
import org.springframework.stereotype.Component;


@Component
public class StudentRepository {

    public Student saveStudent(Student student){

        System.out.println("Inside Repository");
        System.out.println("Exiting Repository");
        return null;
    }
}
