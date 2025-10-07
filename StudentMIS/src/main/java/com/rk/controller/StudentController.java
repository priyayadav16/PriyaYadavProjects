package com.rk.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rk.dto.StudentRequest;
import com.rk.dto.StudentResponse;
import com.rk.entity.Student;
import com.rk.service.StudentService;
@RestController
@RequestMapping("/student")

public class StudentController {
	
	@Autowired
	private StudentService service;

	@GetMapping("/")
	public String msg() {
		return "hello..!";
	}
	//@RequestMapping(value="/add",method=RequestMethod.POST,consumes="application/json",produces="application/json")
	@PostMapping("/add")
	public ResponseEntity<StudentResponse> addStudent(@RequestBody StudentRequest request)
	{
		StudentResponse response=service.addStudent(request);
		return new ResponseEntity<StudentResponse>(response,HttpStatus.CREATED);
	}
	@GetMapping("/list")
	public ResponseEntity<List<Student>>list(){
		List<Student> student=service.getList();
		return new ResponseEntity<List<Student>>(student,HttpStatus.OK);
	}
   @PutMapping("/update/{sid}")
   public ResponseEntity<StudentResponse> update(@PathVariable int sid,@RequestBody StudentRequest request)
   {
	   StudentResponse response=service.update(sid,request);
	return new ResponseEntity<StudentResponse>(response,HttpStatus.CREATED);
}
   @DeleteMapping("/remove/{sid}")
  
public ResponseEntity<String> remove(@PathVariable int sid)
{
	   String status=service.remove(sid);
	   return new ResponseEntity<String>(status,HttpStatus.OK);
}
	
}