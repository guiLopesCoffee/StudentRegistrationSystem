package br.com.dao;

import br.com.classes.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;
import javax.swing.JOptionPane;

public class StudentDAO {
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("Banco-PU");
    
    //Register Student
    public void register(Student student){
        
        EntityManager em = emf.createEntityManager();
        
        try {
            em.getTransaction().begin();
            em.persist(student);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally{
            em.close();
        }
    }
    
    //Delete Student
    public void delete(Student student){
        
        EntityManager em = emf.createEntityManager();
        
        try {
            em.getTransaction().begin();
            
            Student studentToDelete = em.find(Student.class, student.getId());
            if (studentToDelete != null){
                em.remove(studentToDelete);
            }
            
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()){
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
    
    //Find Student
    public List<Student> fildAll(){
        
        EntityManager em = emf.createEntityManager();
        
        try {
            
            return em.createQuery(
                    "select s from Student s",
                    Student.class
            
            ).getResultList();
            
        } finally {
            em.close();
        }
    }
    
    //Find Student by Id
    public List<Student> findById(int id){
        
        EntityManager em = emf.createEntityManager();
        
        try {
            
            return em.createQuery(
                    "select s from Student s where s.id = :id",
                    Student.class
            ).setParameter("id", id).getResultList();
        } finally {
            em.close();
        }
    }
    
    //Find Student by First Name
    public List<Student> findByFirstName(String firstName){
        EntityManager em = emf.createEntityManager();
        
        try {
            return em.createQuery(
                    "select s from Student s where lower(s.firstName) like lower(:name)",
                    Student.class
            ).setParameter("name", "%" + firstName + "%").getResultList();
        } finally {
            em.close();
        }
    }
    
    //Find Student by Last Name
    public List<Student> findByLastName(String lastName){
        EntityManager em = emf.createEntityManager();
        
        try {
            return em.createQuery(
                    "select s from Student s where lower(s.lastName) like lower(:name)",
                    Student.class
            ).setParameter("name", "%" + lastName + "%").getResultList();
        } finally {
            em.close();
        }
    }
    
    //Find Student by Sex
    public List<Student> findBySex(String sex){
        EntityManager em = emf.createEntityManager();
        
        try {
            return em.createQuery(
                    "select s from Student s where lower(s.sex) = lower(:sex)",
                    Student.class
            ).setParameter("sex", sex).getResultList();
        } finally {
            em.close();
        }
    }
    
    //Find Student by Phone Number
    public List<Student> findByPhoneNumber(String phoneNumber){
        EntityManager em = emf.createEntityManager();
        
        try {
            return em.createQuery(
                    "select s from Student s where s.phoneNumber like :phone",
                    Student.class
            ).setParameter("phone", "%" + phoneNumber + "%").getResultList();
        } finally {
            em.close();
        }
    }
    
    //Find Student by Address
    public List<Student> findByAddress (String address){
        EntityManager em = emf.createEntityManager();
        
        try {
            return em.createQuery(
                    "select s from Student s where lower(s.address) like lower (:address)",
                    Student.class
            ).setParameter("address", "%" + address + "%").getResultList();
        } finally {
            em.close();
        }
    }
}
