package com.openwave.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.openwave.dto.file.FileDTO;

@Mapper
public interface FileMapper {

	FileDTO findById(Long fileId);
	
	int insertFile(FileDTO fileDTO);
}
