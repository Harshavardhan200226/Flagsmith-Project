package com.normal.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.normal.entity.MentorShipCase;

public interface MentorshipRepository extends JpaRepository<MentorShipCase, Long> {

	List findAll();

	MentorShipCase save(MentorShipCase mCase);


}
