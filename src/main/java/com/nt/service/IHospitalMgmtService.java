package com.nt.service;

import java.util.List;

import com.nt.model.Hospital;

public interface IHospitalMgmtService {
	public List<Hospital> fetchAllHospitalLocation(String Hloc1,String Hloc2,String Hloc3) throws Exception;

}
