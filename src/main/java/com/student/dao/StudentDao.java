package com.student.dao;

import java.util.List;
import org.hibernate.*;
import org.hibernate.criterion.*;
import com.student.entity.Student;
import com.student.config.HibernateUtil;

public class StudentDao {

    public void saveStudent(Student student) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(student);
        tx.commit();
        session.close();
    }

    public void updateStudent(int id, double marks) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Student st = session.get(Student.class, id);
        if (st != null) {
            st.setMarks(marks);
            session.update(st);
        }
        tx.commit();
        session.close();
    }

    public void deleteStudent(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Student st = session.get(Student.class, id);
        if (st != null) {
            session.delete(st);
        }
        tx.commit();
        session.close();
    }

    public Student getStudentById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Student student = session.get(Student.class, id);
        session.close();
        return student;
    }

    public Double getAvgMarks() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Criteria criteria = session.createCriteria(Student.class);
        criteria.setProjection(Projections.avg("marks"));
        Double avg = (Double) criteria.uniqueResult();
        session.close();
        return avg;
    }

    public Long getCountStudent() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Criteria criteria = session.createCriteria(Student.class);
        criteria.setProjection(Projections.count("sid"));
        Long count = (Long) criteria.uniqueResult();
        session.close();
        return count;
    }

    public List<Student> getStudentListDescByMarks() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Criteria criteria = session.createCriteria(Student.class);
        criteria.addOrder(Order.desc("marks"));
        List<Student> list = criteria.list();
        session.close();
        return list;
    }

    public List<Student> getAllStudents() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Student> list = session.createQuery("from Student", Student.class).list();
        session.close();
        return list;
    }
}
