package in.co.rays.proj04.ctl;

import in.co.rays.proj04.bean.CourseBean;
import in.co.rays.proj04.model.CourseModel;
import in.co.rays.proj04.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/CourseCtl")
public class CourseCtl extends BaseCtl<CourseBean,CourseModel> {

	@Override
	public boolean validate(HttpServletRequest request) {
	  boolean pass=true;
	  
	  if (DataValidator.isNull(request.getParameter("name"))) {
			request.setAttribute("name", "Course Name is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("name"))) {
			request.setAttribute("name", "Course Name contains Alphabetes only");
			pass = false;
		}
	  if (DataValidator.isNull(request.getParameter("duration"))) {
			request.setAttribute("duration", "Course Duration is required");
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("description"))) {
			request.setAttribute("description", "Course Description is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("description"))) {
			request.setAttribute("description", "Course Description contains Alphabetes only");
			pass = false;
		}

	  return pass;
	}
	
	@Override
	public CourseBean populate(HttpServletRequest request) {
		CourseBean bean=new CourseBean();
		bean.setName(request.getParameter("name"));
		bean.setDuration(request.getParameter("duration"));
		bean.setDescription(request.getParameter("description"));
		
		return bean;
	}
	
	@Override
	public String getView() {
		return ORSView.COURSE_VIEW;
	}

	@Override
	public CourseModel getModel() {
		return new CourseModel();
	}

}
