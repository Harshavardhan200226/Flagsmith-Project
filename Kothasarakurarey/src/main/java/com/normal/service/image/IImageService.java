package com.normal.service.image;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.normal.dto.ImageDTO;
import com.normal.model.Image;

public interface IImageService {
	Image getImageById(Long id);
	void deleteImageById(Long id);
	List<ImageDTO> saveImages(Long productId, List<MultipartFile> files);
	void updateImage(MultipartFile file, Long imageId);
	
}
