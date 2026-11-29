package com.normal.Service;

import com.normal.dto.CollegeDTO;
import java.util.List;

public interface CollegeService {
    CollegeDTO createCollege(CollegeDTO dto);
    List<CollegeDTO> getAllColleges();
}
