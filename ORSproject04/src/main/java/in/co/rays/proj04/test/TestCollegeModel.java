package in.co.rays.proj04.test;

import java.sql.Timestamp;
import java.util.Date;

import in.co.rays.proj04.bean.CollegeBean;
import in.co.rays.proj04.model.CollegeModel;

public class TestCollegeModel {
	public static void main(String[] args) {
		testAdd();
	}

	public static void testAdd() {
		CollegeBean bean = new CollegeBean();
		CollegeModel md = new CollegeModel();

		bean.setName("School of Computer Science & IT,DAVV");
		bean.setAddress("DAVV Takshila");
		bean.setState("Madhya Pradesh");
		bean.setCity("Indore");
		bean.setPhoneNo("8109021088");
		bean.setCreatedBy("Admin");
		bean.setModifiedBy("Admin");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
		md.add(bean);

		System.out.println("College Add successfully");
	}

}
