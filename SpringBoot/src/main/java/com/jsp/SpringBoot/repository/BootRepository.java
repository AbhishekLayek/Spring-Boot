package com.jsp.SpringBoot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.SpringBoot.dto.BootDto;

public interface BootRepository extends JpaRepository<BootDto, Integer>{

}
