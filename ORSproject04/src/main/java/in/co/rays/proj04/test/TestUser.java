package in.co.rays.proj04.test;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;

import in.co.rays.proj04.bean.UserBean;
import in.co.rays.proj04.model.UserModel;

public class TestUser {
	
	public static void main(String[] args) {
		
		try {
			registeruser();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	
	private static void registeruser() throws Exception {
		// TODO Auto-generated method stub

		UserModel model = new UserModel();
		UserBean bean = new UserBean();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		bean.setId(2);
		bean.setFirstName("Bhupendra Kumar");
		bean.setLastName("Jain");
		bean.setLogin("bkjain1409@gmail.com");
		bean.setPassword("jain");
		bean.setDob(sdf.parse("1972-08-06"));
		bean.setMobileNo("9827390273");
		bean.setRoleId(2L);
		bean.setGender("Male");

		bean.setCreatedBy("Admin");
		bean.setModifiedBy("Admin");

		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
		model.registerUser(bean);

	}

}
