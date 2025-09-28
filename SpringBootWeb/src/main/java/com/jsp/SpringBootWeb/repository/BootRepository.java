package com.jsp.SpringBootWeb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.SpringBootWeb.dto.BootDto;

public interface BootRepository extends JpaRepository<BootDto, String>{

}
