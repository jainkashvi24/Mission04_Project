package in.co.rays.proj04.ctl;

import in.co.rays.proj04.bean.MarksheetBean;
import in.co.rays.proj04.model.MarksheetModel;
import in.co.rays.proj04.util.DataUtility;
import in.co.rays.proj04.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/MarksheetCtl")
public class MarksheetCtl extends BaseCtl<MarksheetBean, MarksheetModel> {

	@Override
	public boolean validate(HttpServletRequest request) {
		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("rollNo"))) {
			request.setAttribute("rollNo", "Roll No is required");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("studentId"))) {
			request.setAttribute("studentId", "Student id is required");
			pass = false;
		} else if (!DataValidator.isLong(request.getParameter("studentId"))) {
			request.setAttribute("studentId", "Student Id contains numeric only");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("name"))) {
			request.setAttribute("name", "Name is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("name"))) {
			request.setAttribute("name", "Student name contains only alphabets");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("physics"))) {
			request.setAttribute("physics", "Physics is required");
			pass = false;
		} else if (!DataValidator.isInteger(request.getParameter("physics"))) {
			request.setAttribute("physics", "No contains numeric values only");
			pass = false;
		} else if (DataValidator.isNotNull(request.getParameter("physics"))) {
			int physics = DataUtility.getInt(request.getParameter("physics"));
			if (physics > 100) {
				request.setAttribute("physics", "Marks cannot be greater than 100");
				pass = false;
			} else if (physics < 0) {
				request.setAttribute("physics", "Marks cannot be less than 0");
				pass = false;
			}
		}
		if (DataValidator.isNull(request.getParameter("chemistry"))) {
			request.setAttribute("chemistry", "Chemistry No is required");
			pass = false;
		} else if (!DataValidator.isInteger(request.getParameter("chemistry"))) {
			request.setAttribute("chemistry", "No contains numeric values only");
			pass = false;
		} else if (DataValidator.isNotNull(request.getParameter("chemistry"))) {
			int chemistry = DataUtility.getInt(request.getParameter("chemistry"));
			if (chemistry > 100) {
				request.setAttribute("chemistry", "Marks cannot be greater than 100");
				pass = false;
			} else if (chemistry < 0) {
				request.setAttribute("chemistry", "Marks cannot be less than 0");
				pass = false;
			}
		}
		if (DataValidator.isNull(request.getParameter("maths"))) {
			request.setAttribute("maths", "Maths No is required");
			pass = false;
		} else if (!DataValidator.isInteger(request.getParameter("maths"))) {
			request.setAttribute("maths", "No contains numeric values only");
			pass = false;
		} else if (DataValidator.isNotNull(request.getParameter("maths"))) {
			int maths = DataUtility.getInt(request.getParameter("maths"));
			if (maths > 100) {
				request.setAttribute("maths", "Marks cannot be greater than 100");
				pass = false;
			} else if (maths < 0) {
				request.setAttribute("maths", "Marks cannot be less than 0");
				pass = false;
			}
		}

		return pass;
	}

	@Override
	public MarksheetBean populate(HttpServletRequest request) {
		MarksheetBean bean = new MarksheetBean();
		bean.setRollNo(request.getParameter("rollNo"));
		bean.setStudentId(DataUtility.getLong(request.getParameter("studentId")));
		bean.setName(request.getParameter("name"));
		bean.setPhysics(DataUtility.getInt(request.getParameter("physics")));
		bean.setChemistry(DataUtility.getInt(request.getParameter("chemistry")));
		bean.setMaths(DataUtility.getInt(request.getParameter("maths")));
		return bean;
	}

	@Override
	public String getView() {
		return ORSView.MARKSHEET_VIEW;
	}

	@Override
	public MarksheetModel getModel() {
		return new MarksheetModel();
	}

}
