package in.co.rays.proj04.ctl;

import in.co.rays.proj04.bean.SubjectBean;
import in.co.rays.proj04.model.SubjectModel;
import in.co.rays.proj04.util.DataUtility;
import in.co.rays.proj04.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/SubjectCtl")
public class SubjectCtl extends BaseCtl<SubjectBean, SubjectModel> {

	public boolean validate(HttpServletRequest request) {
		  boolean pass=true;
		  
		  if (DataValidator.isNull(request.getParameter("name"))) {
				request.setAttribute("name", "Subject Name is required");
				pass = false;
			} else if (!DataValidator.isName(request.getParameter("name"))) {
				request.setAttribute("name", "Subject Name contains Alphabetes only");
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

			if (DataValidator.isNull(request.getParameter("description"))) {
				request.setAttribute("description", "Subject Description is required");
				pass = false;
			} else if (!DataValidator.isName(request.getParameter("description"))) {
				request.setAttribute("description", "Subject Description contains Alphabetes only");
				pass = false;
			}

		  return pass;
		}
		
		@Override
		public SubjectBean populate(HttpServletRequest request) {
			SubjectBean bean=new SubjectBean();
			bean.setName(request.getParameter("name"));
			bean.setCourseId(DataUtility.getLong(request.getParameter("courseId")));
			bean.setCourseName(request.getParameter("courseName"));
			bean.setDescription(request.getParameter("description"));
			
			return bean;
		}
		
	
	@Override
	public String getView() {
		return ORSView.SUBJECT_VIEW;
	}

	@Override
	public SubjectModel getModel() {
		return new SubjectModel();
	}

}
