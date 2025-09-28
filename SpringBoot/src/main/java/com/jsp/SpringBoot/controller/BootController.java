package com.jsp.SpringBoot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.SpringBoot.dto.BootDto;
import com.jsp.SpringBoot.service.BootService;

@RestController
@RequestMapping("/boots")
public class BootController {
	
	@Autowired
	BootService bs;
	
	@PostMapping
	public String insert(@RequestBody BootDto bdto) {
		return bs.insert(bdto);
	}
	
	@PostMapping("/insall")
	public String insertAll(@RequestBody List<BootDto> bdtolist) {
		return bs.insertAll(bdtolist);
	}
	
	@GetMapping
	public Object fetchById(@RequestBody BootDto bdto) {
		return bs.fetchById(bdto.getId());
	}
	
	@GetMapping("/falls")
	public Object fetchAllData() {
		return bs.fetchAllData();
	}
	
	@PutMapping
	public void update() {
		
	}
	
	@DeleteMapping
	public String deleteById(@RequestBody BootDto bdto) {
		return bs.deleteById(bdto.getId());
	}
	
	@DeleteMapping("/dalls")
	public String deleteAllData() {
		return bs.deleteAllData();
	}
}
