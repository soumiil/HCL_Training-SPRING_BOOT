package in.jecrcfoundation;

import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        Student student1 = context.getBean(Student.class);
        student1.setName("Soumil");
        student1.setCollege("JECRC");
        student1.setDepartment("ECE");

        System.out.println(
                student1.getName() + " " + student1.getCollege() + " " + student1.getDepartment()
        );

        Student student2 = context.getBean(Student.class);
        student2.setName("Rohan");
        student2.setCollege("JECRC");
        student2.setDepartment("CSE");

        System.out.println(
                student2.getName() + " " + student2.getCollege() + " " + student2.getDepartment()
        );
    }
}
