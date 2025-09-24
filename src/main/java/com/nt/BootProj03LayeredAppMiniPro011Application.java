package com.nt;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.controller.HospitalOperationsController;
import com.nt.model.Hospital;

@SpringBootApplication
public class BootProj03LayeredAppMiniPro011Application {
	public static void main(String[] args) {
		try(ConfigurableApplicationContext ctx=SpringApplication.run(BootProj03LayeredAppMiniPro011Application.class, args)){
			HospitalOperationsController controller = ctx.getBean("hosController",HospitalOperationsController.class);
			//invoke the method
			try{
				List<Hospital> list = controller.ShowAllHospitalLocations("warangal", "hyderabad", "borabanda");
				// process the results
				list.forEach(hos->{
					System.out.println(hos);
				});
				
			}
			catch(Exception e) {
				e.printStackTrace();
				System.out.println("Internal Prblem try Again");
			
			}
		}
	}

}
