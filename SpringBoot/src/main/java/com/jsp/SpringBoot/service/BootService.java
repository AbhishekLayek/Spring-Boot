package com.jsp.SpringBoot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.SpringBoot.dao.BootDao;
import com.jsp.SpringBoot.dto.BootDto;

@Service
public class BootService {
	@Autowired
	BootDao bdao;
	
	public String insert(BootDto bdto) {
		return bdao.insert(bdto);
	}
	
	public String insertAll(List<BootDto> bdtolist) {
		return bdao.insertAll(bdtolist);
	}

	public Object fetchById(int id) {
		return bdao.fetchById(id);
	}
	
	public Object fetchAllData() {
		return bdao.fetchAllData();
	}

	public String deleteById(int id) {
		return bdao.deleteById(id);
	}

	public String deleteAllData() {
		return bdao.deleteAllData();
	}
}
