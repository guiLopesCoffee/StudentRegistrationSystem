package br.com.dao;

import br.com.classes.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;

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
            em.remove(student);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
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
}
