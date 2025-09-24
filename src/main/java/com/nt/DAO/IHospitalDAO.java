package com.nt.DAO;

import java.util.List;

import com.nt.model.Hospital;

public interface IHospitalDAO {
	public List<Hospital> getHospitalLocations(String hloc1,String hloc2,String hloc3) throws Exception;

}
