package in.strikes.crudSpringbootDemo.controller;


import in.strikes.crudSpringbootDemo.entity.Student;
import in.strikes.crudSpringbootDemo.service.StudentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/create")
    public String createStudent(@RequestBody Student student){
        System.out.println("Inside Controller ");
       Student createStudent=studentService.createStudent(student);
       System.out.println("Exiting Controller ");
       return "Student Created Successfully";
    }
}
