package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.DAO.IHospitalDAO;
import com.nt.model.Hospital;
@Service("hosService")
public class HospitalServiceImpl implements IHospitalMgmtService {
	@Autowired
	private IHospitalDAO hospitaldao;

	@Override
	public List<Hospital> fetchAllHospitalLocation(String Hloc1, String Hloc2, String Hloc3) throws Exception {
		//convert to lower case
		Hloc1=Hloc1.toLowerCase();
		Hloc2=Hloc2.toLowerCase();
		Hloc3=Hloc3.toLowerCase();
		
		//use DAO
		List<Hospital> list = hospitaldao.getHospitalLocations(Hloc1, Hloc2, Hloc3);
		
		//sort the items in list collections
		list.sort((t1,t2)->t1.getHid().compareTo(t2.getHid()));
		
		return list;
	}

}
