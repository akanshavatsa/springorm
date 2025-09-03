package com.spring.jdbc.dao;

import com.spring.jdbc.entities.Student;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class StudentDao {


    //private HibernateTemplate hibernateTemplate;
    private SessionFactory sessionFactory;

    public SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public void setSessionFactory(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Transactional
    public void insert(Student student) {
        this.sessionFactory.getCurrentSession().persist(student);

    }

    //get once student data
@Transactional
    public Student getStudent(int studentId) {
        return  this.sessionFactory.getCurrentSession().find(Student.class,studentId);

    }

//    public List<Student> getAll()
//    {
//        return this.sessionFactory.getCurrentSession().
//    }
 @Transactional
    public void update(Student student)
    {
        this.sessionFactory.getCurrentSession().merge(student);
    }



    @Transactional
    public void delete(int studentId)
    {
        Session session=sessionFactory.getCurrentSession();
        Student student =session.find(Student.class,studentId);
        if(student!=null)
        {
            session.remove(student);
        }

    }

}

