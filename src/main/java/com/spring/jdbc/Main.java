package com.spring.jdbc;

import com.spring.jdbc.dao.StudentDao;
import com.spring.jdbc.entities.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ApplicationContext con=new ClassPathXmlApplicationContext("config.xml");
        StudentDao studentDao=(StudentDao) con.getBean("studentDao");

        Student student= new Student(2404,"asha ","bangalore");
   //studentDao.insert(student);
        System.out.println("cpmpleted");

        System.out.println( studentDao.getStudent(1327).toString());
       // studentDao.update(student);
        studentDao.delete(1327);




        }
    }
