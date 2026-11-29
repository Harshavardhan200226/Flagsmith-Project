package com.normal.controller;

import java.awt.PageAttributes.MediaType;
import java.net.http.HttpHeaders;
import java.sql.SQLException;
import java.util.List;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.nimbusds.jose.util.Resource;
import com.normal.dto.ImageDTO;
import com.normal.exceptions.ResourceNotFoundException;
import com.normal.model.Image;
import com.normal.response.ApiResponse;
import com.normal.service.image.IImageService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("${api.prefix}/images")
public class ImageController {
	private final IImageService imageService;
	@PostMapping("/upload")
	public ResponseEntity<ApiResponse> saveImages(@RequestParam List<MultipartFile> files, @RequestParam Long productId){
		try {
			List<ImageDTO> imageDTOs=imageService.saveImages(productId, files);
			return ResponseEntity.ok(new ApiResponse("Upload success!, imageDTOs"));
		}catch(Exception e) {
			return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse("Upload failed!",e.getMessage()));
		}
	}
	@GetMapping("/image/download/{imageId}")
	public ResponseEntity<Resource> downloadImage(@PathVariable Long imageId)throws SQLException{
		Image image=imageService.getImageById(imageId);
		ByteArrayResource resource=new ByteArrayResource(image.getImage().getBytes(1,(int)image.getImage().length()));
		return ResponseEntity.ok().contentType(MediaType.parseMediaType(image.getFileType()))
						.header(HttpHeaders.CONTENT_DISPOSITION,"attachment;filename=\""+image.getFileName()+"\"")
						.body(resource);
	}
	@PutMapping("/image/{imageId}/update")
	public ResponseEntity<ApiResponse> updateImage(@PathVariable Long imageId, @RequestBody MultipartFile file){
		try {
			Image image=imageService.getImageById(imageId);
			if(image!=null){
				imageService.updateImage(file,imageId);
				return ResponseEntity.ok(new ApiResponse("Update Success!, null"));
			}
		}catch(ResourceNotFoundException e) {
			return ResponsEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),null));
		}
		return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse("Update failed!",INTERNAL_SERVER_ERROR));
	}
	@DeleteMapping("/image/{imageId}/delete")
	public ResponseEntity<ApiResponse> deleteImage(@PathVariable Long imageId){
		try {
			Image image=imageService/getImageById(imageId);
			if(image!=null) {
				imageService.deleteImageById(imageId);
				return ResponseEntity.ok(new ApiResponse("Delete Success!",null));
			}
		}catch(ResourceNotFoundException e) {
			return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),null));
		}
		return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse("Delete failed!",INTERNAL_SERVER_ERROR));
	}
	
}
