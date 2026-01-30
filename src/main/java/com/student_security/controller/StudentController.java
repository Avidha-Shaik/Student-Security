package com.student_security.controller;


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

import com.student_security.entity.Student;
import com.student_security.repository.StudentRepository;

@RestController
@RequestMapping("/students")
public class StudentController {

	@Autowired
	StudentRepository repo;
	
	@PostMapping
	public Student save(@RequestBody Student s) {
		return repo.save(s);
	}
	
	@GetMapping
	public List<Student> getAll() {
		return repo.findAll();
	}
	
	@PutMapping("/{id}")
	public Student update(@PathVariable Long id, @RequestBody Student s) {
		Student st = repo.findById(id).orElseThrow();
		st.setName(s.getName());
		st.setCourse(s.getCourse());
		st.setFees(s.getFees());
		return repo.save(st);
	}
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		repo.deleteById(id);
	}
}