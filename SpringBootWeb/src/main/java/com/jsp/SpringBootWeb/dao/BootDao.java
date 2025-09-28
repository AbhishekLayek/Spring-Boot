package com.jsp.SpringBootWeb.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.jsp.SpringBootWeb.dto.BootDto;
import com.jsp.SpringBootWeb.repository.BootRepository;

@Repository
public class BootDao {
	
	@Autowired
	BootRepository br;

	public String insert(BootDto bdto) {
		br.save(bdto);
		return "Record Inserted";
	}
	
	public BootDto fetchById(String email) {
		Optional<BootDto> o = br.findById(email);
		if(o.isPresent()) {
			return o.get();
		}
		else {
			return null;
		}
	}

	public String deleteById(String email) {
		Optional<BootDto> o = br.findById(email);
		if(o.isPresent()) {
			br.delete(o.get());
			return "Record Deleted";
		}
		else {
			return "Record Not Found";
		}
	}

	public String deleteAllData() {
		List<BootDto> list = br.findAll();
		if(!list.isEmpty() && list != null) {
			br.deleteAll();
			return "All Record Deleted";
		}
		else {
			return "No Record Found";
		}
	}

	public List<BootDto> fetchAllData() {
		List<BootDto> list = br.findAll();
		if(!list.isEmpty() && list != null) {
			return list;
		}
		else {
			return null;
		}
	}

}
