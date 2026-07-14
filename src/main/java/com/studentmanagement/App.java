package com.studentmanagement;

import com.studentmanagement.config.AppConfig;
import com.studentmanagement.dto.CourseDTO;
import com.studentmanagement.dto.StudentDTO;
import com.studentmanagement.model.Student;
import com.studentmanagement.service.CourseService;
import com.studentmanagement.service.StudentService;
import com.studentmanagement.util.InputUtil;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;

import java.util.List;
import java.util.Scanner;

@RequiredArgsConstructor
public class App {
    @Autowired
    private final StudentService studentService;

    public static void main(String[] args) {
       try(AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class)){
           App app=new App(context.getBean(StudentService.class));

           app.run();
       }
    }

    public  void run() {
        try(Scanner sc=new Scanner(System.in)){
            do{
               int choice=InputUtil.acceptMenuOption(sc);
               switch (choice){
                   case 1:
                       StudentDTO studentDTO=InputUtil.acceptStudentDetailsToSave(sc);
                       studentService.save(studentDTO);
                       System.out.println("Student saved ");
                       break;
                   case 2:
                       Integer studentId=InputUtil.acceptStudentIdToOperate(sc);
                       StudentDTO studentDTO1=studentService.findById(studentId);
                       System.out.println(studentDTO1);
                       break;
                   case 3:
                       studentId=InputUtil.acceptStudentIdToOperate(sc);
                       String coursename=InputUtil.acceptCourseDetailsToUpdate(sc);
                       studentService.update(studentId,coursename);
                       System.out.println("course updated");
                       break;
                   case 4:
                       studentId =InputUtil.acceptStudentIdToOperate(sc);
                       Student student=studentService.deleteById(studentId);
                       System.out.println("student deleted successfully");
                       break;
                   case 5:
                       List<StudentDTO> students=studentService.findAll();
                       if(students.isEmpty()){
                           System.out.println("No students");
                       }else{
                           students.forEach(System.out::println);
                       }break;
                   default:
                       System.out.println("Invalid choice");



               }
            }while(InputUtil.wantToContinue(sc));
        }

    }
}
