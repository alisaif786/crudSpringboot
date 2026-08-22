package in.strikes.crudSpringbootDemo.controller;


import in.strikes.crudSpringbootDemo.entity.Student;
import in.strikes.crudSpringbootDemo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
       Student createStudent=studentService.createStudent(student);
       return ResponseEntity.status(HttpStatus.CREATED).body(createStudent);
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable long id){
        Student studentDetails=studentService.getStudent(id);
        if(studentDetails==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(studentDetails);
    }
    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudents(){
        List<Student> studentList = studentService.getAllStudent();
        if(studentList.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(studentList);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable long id,
            @RequestBody Student student) {

        Student studentResponse = studentService.updateStudent(id, student);

        if (studentResponse == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentResponse);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable long id){
        Boolean isDeleted=studentService.deleteStudent(id);
        if(!isDeleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record Deleted");
    }
}
