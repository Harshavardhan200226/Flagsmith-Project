package com.studentmarksreport.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.studentmarksreport.entity.Student;
import com.studentmarksreport.service.StudentService;
@RestController
@RequestMapping("/students")
public class StudentController {
	@Autowired
	private StudentService service;
	@PostMapping
	public Student add(@RequestBody Student s){
		return service.addStudent(s);
	}
	@GetMapping
	public List<Student> getAll(){
		return service.getAllStudents();
	}
	@GetMapping("/{id}")
	public Student getOne(@PathVariable int id) {
		return service.getStudent(id);
	}
	@PutMapping("/{id}")
	public Student updateStudent(@PathVariable int id, @RequestBody Student s) {
	    return service.updateStudent(id,s);
	}
	@DeleteMapping("{id}")
	public String deleteStudent(@PathVariable int id) {
		service.deleteStudent(id);
		return "student deleted successfully";
	}
	@GetMapping("/search/{name}")
	public List<Student>search(@PathVariable String name) {
		return service.searchByName(name);
	}
}
