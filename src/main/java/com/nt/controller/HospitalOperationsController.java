package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.nt.model.Hospital;
import com.nt.service.IHospitalMgmtService;

@Controller("hosController")
public class HospitalOperationsController {
	@Autowired
	private IHospitalMgmtService service;
	
	public List<Hospital> ShowAllHospitalLocations(String Hloc1,String Hloc2,String Hloc3) throws Exception{
		//use service 
		List<Hospital> list = service.fetchAllHospitalLocation(Hloc1, Hloc2, Hloc3);
		
		return list;
		
	}
	

}
