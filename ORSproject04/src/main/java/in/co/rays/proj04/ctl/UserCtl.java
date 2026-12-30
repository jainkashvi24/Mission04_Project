package in.co.rays.proj04.ctl;

import in.co.rays.proj04.bean.UserBean;
import in.co.rays.proj04.model.UserModel;
import in.co.rays.proj04.util.DataUtility;
import in.co.rays.proj04.util.DataValidator;
import in.co.rays.proj04.ctl.ORSView;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/UserCtl")
public class UserCtl extends BaseCtl<UserBean, UserModel> {

	@Override
	public boolean validate(HttpServletRequest request) {
		boolean pass = true;
		if (DataValidator.isNull(request.getParameter("firstName"))) {
			request.setAttribute("firstName", "First Name is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("firstName"))) {
			request.setAttribute("firstName", "First Name contains Alphabetes only");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("lastName"))) {
			request.setAttribute("lastName", "Last Name is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("lastName"))) {
			request.setAttribute("lastName", "Last Name contains Alphebetes only");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("login"))) {
			request.setAttribute("login", "Login is required");
			pass = false;
		} else if (!DataValidator.isEmail(request.getParameter("login"))) {
			request.setAttribute("login", "Login contains @gmail.com");
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("password"))) {
			request.setAttribute("password", "Password is required");
			pass = false;
		} else if (!DataValidator.isPassword(request.getParameter("password"))) {
			request.setAttribute("password", " Password contains special character,capital,numeric");
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("dob"))) {
			request.setAttribute("dob", "Date of Birth is required");
			pass = false;
		} else if (!DataValidator.isDate(request.getParameter("dob"))) {
			request.setAttribute("dob", "Date contains year,month,date");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("mobileNo"))) {
			request.setAttribute("mobileNo", "Mobile No is required");
			pass = false;
		} else if (!DataValidator.isMobileNo(request.getParameter("mobileNo"))) {
			request.setAttribute("mobileNo", "Mobile No contains numeric value only");
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("roleId"))) {
			request.setAttribute("roleId", "Role Id is required");
			pass = false;
		} else if (!DataValidator.isLong(request.getParameter("roleId"))) {
			request.setAttribute("roleId", "Role Id contains numeric value only");
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("gender"))) {
			request.setAttribute("gender", "Gender is required");
			pass = false;
		}
		if (!DataValidator.isName(request.getParameter("gender"))) {
			request.setAttribute("gender", "Gender contains alphabets only ");
			pass=false;
		}

		return pass;
	}

	@Override
	public UserBean populate(HttpServletRequest request) {
		UserBean bean = new UserBean();
		bean.setFirstName(request.getParameter("firstName"));
		bean.setLastName(request.getParameter("lastName"));
		bean.setLogin(request.getParameter("login"));
		bean.setPassword(request.getParameter("password"));
		bean.setDob(DataUtility.getDate(request.getParameter("dob")));
		bean.setMobileNo(request.getParameter("mobileNo"));
		bean.setRoleId(DataUtility.getLong(request.getParameter("roleId")));
		bean.setGender(request.getParameter("gender"));

		return bean;
	}

	@Override
	public String getView() {

		return ORSView.USER_VIEW;
	}

	@Override
	public UserModel getModel() {

		return new UserModel();
	}

}
