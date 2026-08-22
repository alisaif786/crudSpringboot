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
    public Student getStudent(long id){
        Optional<Student> res=studentRepository.findById(id);
        return res.orElse(null);
    }
    public List<Student> getAllStudent(){
        List<Student> studentList=studentRepository.findAll();
        return studentList;
    }
    public Student updateStudent(long id,  Student studentReq){
        Optional<Student> res=studentRepository.findById(id);

        if(res.isEmpty()){
            return null;
        }
        Student student = res.get();
        student.setName(studentReq.getName());
        student.setRollno(studentReq.getRollno());
        student.setSubject(studentReq.getSubject());
        student.setEmail(studentReq.getEmail());
        student.setAge(studentReq.getAge());

        return studentRepository.save(student);
    }

    public boolean deleteStudent(long id){
        Boolean isStudent = studentRepository.existsById(id);
        if(!isStudent){
            return false;
        }
         studentRepository.deleteById(id);
        return isStudent;
    }
}
