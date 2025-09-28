package com.jsp.SpringBoot.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.jsp.SpringBoot.dto.BootDto;
import com.jsp.SpringBoot.repository.BootRepository;

@Repository
public class BootDao {
	@Autowired
	BootRepository br;
	
	public String insert(BootDto bdto) {
		br.save(bdto);
		return "Record Inserted";
	}
	
	public String insertAll(List<BootDto> bdtolist) {
		br.saveAll(bdtolist);
		return "All Record Inserted";
	}
	
	public Object fetchById(int id) {
		Optional<BootDto> o = br.findById(id);
		if(o.isPresent()) {
			return o.get();
		}
		else {
			return "Record Not Found";
		}
	}
	
	public Object fetchAllData() {
		List<BootDto> list = br.findAll();
		if(!list.isEmpty() && list != null) {
			return list;
		}
		else {
			return "No Record Found";
		}
	}

	public String deleteById(int id) {
		Optional<BootDto> o = br.findById(id);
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
}
