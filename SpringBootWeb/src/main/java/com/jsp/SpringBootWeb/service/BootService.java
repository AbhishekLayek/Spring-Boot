package com.jsp.SpringBootWeb.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.SpringBootWeb.dao.BootDao;
import com.jsp.SpringBootWeb.dto.BootDto;

@Service
public class BootService {
	
	@Autowired
	BootDao bdao;

	public String insert(BootDto bdto) {
		return bdao.insert(bdto);
	}
	
	public BootDto fetchById(String email) {
		return bdao.fetchById(email);
	}
	
	public List<BootDto> fetchAllData() {
		return bdao.fetchAllData();
	}

	public String deleteById(String email) {
		return bdao.deleteById(email);
	}

	public String deleteAllData() {
		return bdao.deleteAllData();
	}
}
