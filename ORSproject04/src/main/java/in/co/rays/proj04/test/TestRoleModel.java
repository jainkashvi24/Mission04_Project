package in.co.rays.proj04.test;

import java.util.Date;
import java.sql.Timestamp;

import in.co.rays.proj04.bean.RoleBean;
import in.co.rays.proj04.model.RoleModel;

public class TestRoleModel {

	public static void main(String[] args) {
		// testAdd();
		//testUpdate();
	}

	public static void testAdd() {
		RoleBean bean = new RoleBean();
		RoleModel md = new RoleModel();

		bean.setName("Admin");
		bean.setDescription("Admin");

		bean.setCreatedBy("Admin");
		bean.setModifiedBy("Admin");

		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
		md.add(bean);
		System.out.println("Role Add Successfully");
	}

	public static void testUpdate() {
		RoleBean bean = new RoleBean();
		RoleModel model = new RoleModel();

		bean.setId(1);
		bean.setName("Admin");
		bean.setDescription("Admin");

		bean.setCreatedBy("Admin");
		bean.setModifiedBy("Admin");

		model.update(bean);
		System.out.println("Role Updated Sucessfully");
	}

}
