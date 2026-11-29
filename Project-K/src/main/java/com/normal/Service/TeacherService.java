package com.normal.Service;

import java.util.List;

import com.normal.dto.StudentDTO;
import com.normal.dto.TeacherDTO;

public interface TeacherService {
	 	TeacherDTO createStudent(TeacherDTO teacherDTO);
	 	TeacherDTO getTeacherById(Long id);
	    List<TeacherDTO> getAllTeachers();
	    TeacherDTO updateStudent(Long id, TeacherDTO teacherDTO);
	    void deleteTeacher(Long id);
}
