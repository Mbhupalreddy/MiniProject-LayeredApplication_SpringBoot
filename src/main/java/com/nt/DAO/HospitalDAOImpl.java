package com.nt.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.nt.model.Hospital;

@Repository("hosDAO")
public class HospitalDAOImpl  implements IHospitalDAO{

  
	private static final String GET_HOS_QUERY="SELECT HID,HNAME,DEPT,HLOCATION,HBUDGET FROM HOSPITAL WHERE HLOCATION IN(?,?,?) ORDER BY HLOCATION";
	@Autowired
	private DataSource ds;
	List<Hospital> list=new ArrayList<Hospital>();

    
	
	@Override
	public List<Hospital> getHospitalLocations(String hloc1, String hloc2, String hloc3) throws Exception {
		try(Connection con=ds.getConnection();
			PreparedStatement ps=con.prepareStatement(GET_HOS_QUERY)	){
			System.err.println(con);
			//set the values to param
			ps.setString(1, hloc1);
			ps.setString(2, hloc2);
			ps.setString(3, hloc3);
			
			//execute the sql records
			try(ResultSet rs=ps.executeQuery();){
				//copy each record to obj model class
				while(rs.next()) {
					//copy each record to hospital class
					Hospital hos = new Hospital();
					hos.setHid(rs.getInt(1));
					hos.setHname(rs.getString(2));
					hos.setDept(rs.getString(3));
					hos.setLocation(rs.getString(4));
					hos.setHbudget(rs.getInt(5));
					//add each obj to list
					list.add(hos);
				}
			}
			
		}
		catch(SQLException se) {
			se.printStackTrace();
			throw se;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

		return list;
	}

}
