package com.studentmarksreport.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.studentmarksreport.entity.Student;
import com.studentmarksreport.Repository.StudentRepository;
import java.util.*;
@Service
public class StudentService {
	@Autowired 
	private StudentRepository repo;
	public Student addStudent(Student s) {
		return repo.save(s);
	}
	public List<Student> getAllStudents(){
		return repo.findAll();
	}
	public Student getStudent(int id) {
		return repo.findById(id).orElse(null);
	}
	public Student updateStudent(int id, Student s) {
		Student old=repo.findById(id).orElse(null);
		if(old!=null) {
			old.setName(s.getName());
			old.setTelugu(s.getTelugu());
			old.setHindi(s.getHindi());
			old.setEnglish(s.getEnglish());
			old.setMaths(s.getMaths());
			old.setSocial(s.getSocial());
			return repo.save(old);
		}
		return null;
	}
	public void deleteStudent(int id) {
		repo.deleteById(id);
		System.out.println("Student is successfully deleted");
	}
	public List<Student> searchByName(String name){
		return repo.findByName(name);
	}
	

}
