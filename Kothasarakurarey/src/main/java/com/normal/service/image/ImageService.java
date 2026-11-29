package com.normal.service.image;

import java.util.ArrayList;
import java.util.List;

import javax.sql.rowset.serial.SerialBlob;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.normal.dto.ImageDTO;
import com.normal.model.Image;
import com.normal.model.Product;
import com.normal.repository.ImageRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ImageService implements IImageService{
	private final ImageRepository imageRepository;
	private final IProductService productService;
	@Override
	public void getImageById(Long id) {
		return imageRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No image found with id:"+id));
	}
	@Override
	public void deleteImageById(Long id) {
		imageRepository.findById(id).ifPresentOrElse(imageRepository::delete, () ->{
			throw new ResourceNotFoundException("No image found with id:"+id);
		});
	}
	@Override
	public List<ImageDTO> saveImage(Long product, List<MultipartFile> files){
		Product product=productService.getProductById(productId);
		List<ImageDTO> savedImageDTO=new ArrayList<>();
		for(MultipartFile :files) {
			try {
				Image image=new Image();
				image.setFileName(file.getOriginalFileName());
				image.setFileType(file.getContentType());
				image.setImage(new SerialBlob(file.getBytes()));
				image.setProduct(product);
				String buildDownloadUrl(buildDownloadUrl+savedImage.getId());
				imageRepository.save(savedImage);
				ImageDTO imageDTO=new ImageDTO();
				imageDTO.setId(savedImage.getId());
				imageDTO.setFileName(savedImage.getFileName());
				imageDTO.setDownloadUrl(savedImage.getDownloadUrl());
				savedImageDTO.add(imageDTO);
			} catch(IOException | SQLException e) {
				throw new RuntimeException(e.getMessage());
			}
		}
		return savedImageDTO;
	}
	@Override
	public void updateImage(MultipartFile file, Long imageId) {
		Image image=getImageById(imageId);
		try {
			image.setFileName(file.getOriginalFilename());
			image.setFileType(file.getContentType());
			image.setImage(new SerialBlob(file.getBytes()));
			imageRepository.save(image);
		}catch(IOException | SQLException e) {
			throw new RuntimeException(e.getMessage());
		}
	}
}
