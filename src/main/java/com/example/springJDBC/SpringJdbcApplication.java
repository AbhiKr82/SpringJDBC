package com.example.springJDBC;

import com.example.springJDBC.model.Student;
import com.example.springJDBC.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringJdbcApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(SpringJdbcApplication.class, args);

        Student student=context.getBean(Student.class);

//        student.setRollNo(105);
//        student.setName("Satym Singh");
//        student.setMarks(56);

        StudentService service= context.getBean(StudentService.class);


        //service.addStudent(student);

        List<Student> studentLists= service.getStudents();
        print(studentLists);

	}

    public static void print(List<Student> studentLists){

        System.out.println("RollNo      StudentName          marks");
        for(Student s:studentLists){
            System.out.println(s.getRollNo()+"       "+s.getName()+"            "+s.getMarks());
        }
    }

}
