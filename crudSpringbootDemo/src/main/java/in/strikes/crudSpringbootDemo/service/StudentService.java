package in.strikes.crudSpringbootDemo.service;

import in.strikes.crudSpringbootDemo.entity.Student;
import in.strikes.crudSpringbootDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }
    public Student createStudent(Student studentReq){
        System.out.println("Inside Service ");
        Student studentResp=studentRepository.saveStudent(studentReq);
        System.out.println("Exiting Service ");
        return studentResp;
    }
}
