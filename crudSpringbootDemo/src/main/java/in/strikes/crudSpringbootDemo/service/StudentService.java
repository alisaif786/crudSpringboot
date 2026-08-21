package in.strikes.crudSpringbootDemo.service;

import in.strikes.crudSpringbootDemo.entity.Student;
import in.strikes.crudSpringbootDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository){

        this.studentRepository=studentRepository;
    }
    public Student createStudent(Student studentReq){
        Student studentResp=studentRepository.save(studentReq);
        return studentResp;
    }
    public Student getDetails(long id){
        Optional<Student> res=studentRepository.findById(id);
        return res.orElse(null);
    }
    public List<Student> getAllStudent(){
        List<Student> studentList=studentRepository.findAll();
        return studentList;
    }
}
