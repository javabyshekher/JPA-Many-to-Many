package in.ashokit.runner;

import in.ashokit.entity.Course;
import in.ashokit.entity.Student;
import in.ashokit.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class MyApplicationRunner implements ApplicationRunner {
    @Autowired
    StudentRepository studentRepo;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        addStudent();
    }

    private void addStudent() {
        Student stu1 = new Student();
        stu1.setId(1); stu1.setName("A");

        Course c1 = new Course();
        c1.setId(101); c1.setName("Java");

        Student stu2 = new Student();
        stu2.setId(2); stu2.setName("B");

        Course c2 = new Course();
        c2.setId(102); c2.setName("Python");

        Course c3 = new Course();
        c3.setId(103); c3.setName("Oracle");

        stu1.addCourse(c1);
        stu1.addCourse(c2);

        stu2.addCourse(c1);
        stu2.addCourse(c2);
        stu2.addCourse(c3);

        studentRepo.save(stu1);
        studentRepo.save(stu2);

    }
}
