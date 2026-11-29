package com.normal.Service;

import com.normal.dto.CollegeDTO;
import com.normal.model.College;
import com.normal.Repository.CollegeRepository;
import com.normal.Service.CollegeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CollegeServiceImpl implements CollegeService {

    private final CollegeRepository collegeRepository;

    public CollegeServiceImpl(CollegeRepository collegeRepository) {
        this.collegeRepository = collegeRepository;
    }

    @Override
    public CollegeDTO createCollege(CollegeDTO dto) {
        if (dto.getName() == null || dto.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("College name cannot be empty");
        }

        College college = new College();
        college.setName(dto.getName());
        college.setCode(dto.getCode());

        College savedCollege = collegeRepository.save(college);
        return new CollegeDTO(savedCollege.getId(), savedCollege.getName(), savedCollege.getCode());
    }

    @Override
    public List<CollegeDTO> getAllColleges() {
        return collegeRepository.findAll()
                .stream()
                .map(c -> new CollegeDTO(c.getId(), c.getName(), c.getCode()))
                .collect(Collectors.toList());
    }
}
