package in.co.rays.proj04.ctl;

import in.co.rays.proj04.bean.StudentBean;
import in.co.rays.proj04.model.StudentModel;
import in.co.rays.proj04.util.DataUtility;
import in.co.rays.proj04.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/StudentCtl")
public class StudentCtl extends BaseCtl<StudentBean, StudentModel> {

	@Override
	public boolean validate(HttpServletRequest request) {
		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("firstName"))) {
			request.setAttribute("firstName", "First Name is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("firstName"))) {
			request.setAttribute("firstName", "First Name contains alphabets");
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("lastName"))) {
			request.setAttribute("lastname", "Last Name is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("lastName"))) {
			request.setAttribute("lastName", "Last Name contains alphabets");
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("dob"))) {
			request.setAttribute("dob", "Date of birth is required");
			pass = false;
		} else if (!DataValidator.isDate(request.getParameter("dob"))) {
			request.setAttribute("dob", "Date of Birth must be in correct format");
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("gender"))) {
			request.setAttribute("gender", "Gender is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("gender"))) {
			request.setAttribute("gender", "Gender contains alphabets only");
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("mobileNo"))) {
			request.setAttribute("mobileNo", "Mobile No is required");
			pass = false;
		} else if (!DataValidator.isMobileNo(request.getParameter("mobileNo"))) {
			request.setAttribute("mobileNo", "Mobile No only contains number only");
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("email"))) {
			request.setAttribute("email", "Email is required");
			pass = false;
		} else if (!DataValidator.isEmail(request.getParameter("email"))) {
			request.setAttribute("email", "Email must contaions @ & ends with .com");
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("collegeId"))) {
			request.setAttribute("collegeId", "College Id is required");
			pass = false;
		} else if (!DataValidator.isLong(request.getParameter("collegeId"))) {
			request.setAttribute("collegeId", "College id contains number only");
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("collegeName"))) {
			request.setAttribute("collegeName", "College Name is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("collegeName"))) {
			request.setAttribute("collegeName", "College Name contains alphabets only");
			pass = false;
		}

		return pass;
	}

	@Override
	public StudentBean populate(HttpServletRequest request) {
		StudentBean bean = new StudentBean();
		bean.setFirstName(request.getParameter("firstName"));
		bean.setLastName(request.getParameter("lastName"));
		bean.setDob(DataUtility.getDate(request.getParameter("dob")));
		bean.setGender(request.getParameter("gender"));
		bean.setMobileNo(request.getParameter("mobileNo"));
		bean.setEmail(request.getParameter("email"));
		bean.setCollegeId(DataUtility.getLong(request.getParameter("collegeId")));
		bean.setCollegeName(request.getParameter("collegeName"));

		return bean;
	}

	@Override
	public String getView() {
		return ORSView.STUDENT_VIEW;
	}

	@Override
	public StudentModel getModel() {
		return new StudentModel();
	}

}
