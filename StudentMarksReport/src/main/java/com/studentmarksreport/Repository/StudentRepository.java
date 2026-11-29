package com.studentmarksreport.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.studentmarksreport.entity.Student;
import java.util.List;
public interface StudentRepository extends JpaRepository<Student,Integer> {
	List<Student> findByName(String Name);
}
