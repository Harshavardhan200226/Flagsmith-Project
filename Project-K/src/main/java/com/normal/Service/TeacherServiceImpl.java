package com.normal.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.normal.Repository.CollegeRepository;
import com.normal.Repository.TeacherRepository;
import com.normal.dto.TeacherDTO;
import com.normal.model.College;
import com.normal.model.Teacher;

@Service
public class TeacherServiceImpl implements TeacherService{
	@Autowired TeacherRepository teacherRepository;
	@Autowired CollegeRepository collegeRepository;
	public TeacherDTO createStudent(TeacherDTO teacherDTO) {
		Teacher teacher=mapToEntity(teacherDTO);
		Teacher savedTeacher=teacherRepository.save(teacher);
		return mapToDTO(teacher);
	}
	private TeacherDTO mapToDTO(Teacher teacher) {
		TeacherDTO tdto=new TeacherDTO();
		tdto.setName(teacher.getName());
		tdto.setEmail(teacher.getEmail());
		tdto.setDepartment(teacher.getDepartment());
		
		return tdto;
	}
	private Teacher mapToEntity(TeacherDTO teacherDTO) {
		Teacher t=new Teacher();
		t.setName(teacherDTO.getName());
		t.setEmail(teacherDTO.getEmail());
		t.setDepartment(teacherDTO.getDepartment());
		return null;
	}
	@Override
	public TeacherDTO getTeacherById(Long id) {
		Teacher teacher=teacherRepository.findById(id).orElseThrow(()-> new RuntimeException("Teacher not found with ID: " + id));
		return mapToDTO(teacher);
	}
	@Override
	public List<TeacherDTO> getAllTeachers() {
		return teacherRepository.findAll()
				.stream()
				.map(this::mapToDTO)
				.collect(Collectors.toList());
	}
	@Override
	public TeacherDTO updateStudent(Long id, TeacherDTO teacherDTO) {
		Teacher teacher=teacherRepository.findById(id).orElseThrow(()-> new RuntimeException("Teacher not found with ID:"+ id));
		teacher.setName(teacherDTO.getName());
		teacher.setEmail(teacherDTO.getEmail());
		teacher.setDepartment(teacherDTO.getDepartment());
		Teacher savedTeacher=teacherRepository.save(teacher);
		return  mapToDTO(savedTeacher);
	}
	@Override
	public void deleteTeacher(Long id) {
		Teacher teacher=teacherRepository.findById(id).orElseThrow(() -> new RuntimeException("Teacher is not found with Id:"+id));
		teacherRepository.delete(teacher);
		
	}

}
