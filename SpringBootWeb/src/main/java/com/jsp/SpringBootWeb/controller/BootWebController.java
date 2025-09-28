package com.jsp.SpringBootWeb.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.jsp.SpringBootWeb.dto.BootDto;
import com.jsp.SpringBootWeb.service.BootService;

@Controller
@RequestMapping("/boots")
public class BootWebController {
	
	@Autowired
	BootService bs;
	
	@Autowired
	ModelAndView mav;
	
	@GetMapping("/cindex")
	public String callIndexHtml() {
		return "index.html";
	}
	
	@GetMapping("/cin")
	public String callInsertHtml() {
		return "insert.html";
	}
	
	@GetMapping("/cfid")
	public String callFetchByIdHtml() {
		return "findbyid.html";
	}
	
	@GetMapping("/cdid")
	public String callDeleteByIdHtml() {
		return "deletebyid.html";
	}
	
	
	@ResponseBody
	@PostMapping("/insert")
	public String insert(@ModelAttribute BootDto bdto) {
		return bs.insert(bdto);
	}
	
	@GetMapping("/fid")
	public ModelAndView fetchById(@ModelAttribute BootDto bdto) {
		BootDto b = bs.fetchById(bdto.getEmail());
		if(b != null) {
			mav.addObject("res", b);
			mav.setViewName("displaydata.html");
		}
		else {
			mav.addObject("res", "No Record Found");
			mav.setViewName("display.html");
		}
		return mav;
	}
	
	@GetMapping("fall")
	public ModelAndView fetchAllData() {
		List<BootDto> list =  bs.fetchAllData();
		if(list != null) {
			mav.addObject("res", list);
			mav.setViewName("displayalldata.html");
		}
		else {
			mav.addObject("res", "Record Not Found");
			mav.setViewName("display.html");
		}
		return mav;
	}
	
	@ResponseBody
	@PostMapping("/did")
	public String deleteById(@ModelAttribute BootDto bdto) {
		return bs.deleteById(bdto.getEmail());
	}
	
	@ResponseBody
	@GetMapping("/dall")
	public String deleteAllData() {
		return bs.deleteAllData();
	}
}
