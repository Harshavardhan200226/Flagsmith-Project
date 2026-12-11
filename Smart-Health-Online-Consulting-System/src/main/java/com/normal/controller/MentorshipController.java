package com.normal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.normal.entity.MentorShipCase;
import com.normal.repository.MentorshipRepository;

@RestController
@RequestMapping("/api/mentorship")
@CrossOrigin(origins = "*")
public class MentorshipController {

    @Autowired private MentorshipRepository mentorshipRepo;

    @GetMapping("/all")
    public List<MentorshipRepository> getAllCases() {
        return mentorshipRepo.findAll();
    }

    @PostMapping("/ask")
    public MentorShipCase submitCase(@RequestBody MentorShipCase mCase) {
        mCase.setStatus("OPEN");
        return mentorshipRepo.save(mCase);
    }

    @PutMapping("/{id}/reply")
    public MentorShipCase replyCase(@PathVariable Long id, @RequestBody String advice) {
        MentorShipCase mCase = mentorshipRepo.findById(id).orElseThrow();
        if (mCase != null) {
            mCase.setConsultantAdvice(advice);
            mCase.setStatus("RESOLVED");
            return mentorshipRepo.save(mCase);
        }
        return null;
    }
}
