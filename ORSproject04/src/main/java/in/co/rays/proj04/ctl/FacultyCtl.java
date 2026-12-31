package in.co.rays.proj04.ctl;

import in.co.rays.proj04.bean.FacultyBean;
import in.co.rays.proj04.model.FacultyModel;
import in.co.rays.proj04.util.DataUtility;
import in.co.rays.proj04.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/FacultyCtl")
public class FacultyCtl extends BaseCtl<FacultyBean, FacultyModel> {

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
		
		
		if (DataValidator.isNull(request.getParameter("dob"))) {
			request.setAttribute("dob", "Date of Birth is required");
			pass = false;
		} else if (!DataValidator.isDate(request.getParameter("dob"))) {
			request.setAttribute("dob", "Date contains year,month,date");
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
		
		if (DataValidator.isNull(request.getParameter("mobileNo"))) {
			request.setAttribute("mobileNo", "Mobile No is required");
			pass = false;
		} else if (!DataValidator.isMobileNo(request.getParameter("mobileNo"))) {
			request.setAttribute("mobileNo", "Mobile No contains numeric value only");
			pass = false;
		}
		
		if (DataValidator.isNull(request.getParameter("email"))) {
			request.setAttribute("email", "Email is required");
			pass = false;
		} else if (!DataValidator.isEmail(request.getParameter("email"))) {
			request.setAttribute("email", "email contains @gmail.com");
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
			request.setAttribute("collegeName", "College Name only contains alphabets");
			pass = false;
		}
		
		if (DataValidator.isNull(request.getParameter("courseId"))) {
			request.setAttribute("courseId", "Course Id is required");
			pass = false;
		}else if(!DataValidator.isLong(request.getParameter("courseId"))) {
			request.setAttribute("courseId", "Course Id contains numeric value only");
			pass=false;
		}
	  
	  if (DataValidator.isNull(request.getParameter("courseName"))) {
			request.setAttribute("courseName", "Course Name is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("courseName"))) {
			request.setAttribute("courseName", "Course Name contains Alphabetes only");
			pass = false;
		}
	  
	  if (DataValidator.isNull(request.getParameter("subjectId"))) {
			request.setAttribute("subjectId", "Subject Id is required");
			pass = false;
		}else if(!DataValidator.isLong(request.getParameter("subjectId"))) {
			request.setAttribute("subjectId", "Subject Id contains numeric value only");
			pass=false;
		}
	  
	  if (DataValidator.isNull(request.getParameter("subjectName"))) {
			request.setAttribute("subjectName", "Subject Name is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("subjectName"))) {
			request.setAttribute("subjectName", "Subject Name contains Alphabetes only");
			pass = false;
		}
		
		return pass;
	}
	
	@Override
	public FacultyBean populate(HttpServletRequest request) {
		FacultyBean bean=new FacultyBean();
		bean.setFirstName(request.getParameter("firstName"));
		bean.setLastName(request.getParameter("lastName"));
		bean.setDob(DataUtility.getDate(request.getParameter("dob")));
		bean.setGender(request.getParameter("gender"));
		bean.setMobileNo(request.getParameter("mobileNo"));
		bean.setEmail(request.getParameter("email"));
		bean.setCollegeId(DataUtility.getLong(request.getParameter("collegeId")));
		bean.setCollegeName(request.getParameter("collegeName"));
		bean.setCourseId(DataUtility.getLong(request.getParameter("courseId")));
		bean.setCourseName(request.getParameter("courseName"));
		bean.setSubjectId(DataUtility.getLong(request.getParameter("subjectId")));
		bean.setSubjectName(request.getParameter("subjectName"));
		
		return bean;
	}

	
	@Override
	public String getView() {
		return ORSView.FACULTY_VIEW;
	}

	@Override
	public FacultyModel getModel() {
		return new FacultyModel();
	}

}
