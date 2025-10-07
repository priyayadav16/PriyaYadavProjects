package com.rk.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rk.dto.StudentRequest;
import com.rk.dto.StudentResponse;
import com.rk.entity.Student;
import com.rk.repo.Studentrepo;
import com.rk.util.Status;
@Service
public class StudentService {
@Autowired
private Studentrepo repo;
@Autowired
private StudentResponse studentResponse;
	public StudentResponse addStudent(StudentRequest request) {
		
		extracted(request);
		return studentResponse;
	}
	private void extracted(StudentRequest request) {
		Student st=new Student();
		st.setAddress(request.getAddress());
		st.setMobile(request.getMobile());
		st.setName(request.getName());
		Student response=repo.save(st);
		if(response !=null)
		{
			studentResponse.setResponse(response);
			studentResponse.setStatus(Status.SUCCESS);
		}
		else
		{
			studentResponse.setResponse(response);
			studentResponse.setStatus(Status.FAIL);
		}
	}
	public List<Student> getList() {
		
		return repo.findAll();
	}
  public StudentResponse update(int sid, StudentRequest request) {
		// TODO Auto-generated method stub
		Student student=repo.findById(sid).get();
		   if(student!=null)
		   {
			   if(request.getAddress()!=null)
				   student.setAddress(request.getAddress());
			   if(request.getName()!=null)
				   student.setName(request.getName());  
			   if(request.getMobile()!=0) {
				   student.setMobile(request.getMobile());
			   }
	      }
	    
	    setResponse(request,student);

		return studentResponse;
	}
  private void setResponse(StudentRequest request, Student st) {
	// TODO Auto-generated method stub

	  
	    extracted(request);
	    Student response=repo.save(st);
		if(response !=null)
		{
			studentResponse.setResponse(response);
			studentResponse.setStatus(Status.SUCCESS);
		}
		else
		{
			studentResponse.setResponse(request);
			studentResponse.setStatus(Status.FAIL);
		}
  }
  public String remove(int sid) {
	// TODO Auto-generated method stub
	  String status="";
	  Student student=repo.findById(sid).get();
	  if(student!=null) {
		  repo.delete(student);
		  status="Record deleted successfully...!";
	  }
	  else
	  {
		  status="Record not presented";
	  }
	return status;
  }
}