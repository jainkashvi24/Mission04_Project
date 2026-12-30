package in.co.rays.proj04.ctl;

import in.co.rays.proj04.bean.CollegeBean;
import in.co.rays.proj04.model.CollegeModel;
import in.co.rays.proj04.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/CollegeCtl")
public class CollegeCtl extends BaseCtl<CollegeBean, CollegeModel> {

	@Override
	public boolean validate(HttpServletRequest request) {
		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("name"))) {
			request.setAttribute("name", "Name is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("name"))) {
			request.setAttribute("name", "Name only contains alphabets");
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("address"))) {
			request.setAttribute("address", "Address is required");
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("state"))) {
			request.setAttribute("state", "State is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("state"))) {
			request.setAttribute("state", "State contains only alphabets");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("city"))) {
			request.setAttribute("city", "City is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("city"))) {
			request.setAttribute("city", "City contains only alphabets");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("phoneNo"))) {
			request.setAttribute("phoneNo", "Phone No is required");
			pass = false;
		} else if (!DataValidator.isPhoneNo(request.getParameter("phoneNo"))) {
			request.setAttribute("phoneNo", "Phone No contains numeric value only");
			pass = false;
		}

		return pass;
	}

	@Override
	public CollegeBean populate(HttpServletRequest request) {
		CollegeBean bean = new CollegeBean();
		bean.setName(request.getParameter("name"));
		bean.setAddress(request.getParameter("address"));
		bean.setState(request.getParameter("state"));
		bean.setCity(request.getParameter("city"));
		bean.setPhoneNo(request.getParameter("phoneNo"));

		return bean;
	}

	@Override
	public String getView() {
		return ORSView.COLLEGE_VIEW;
	}

	@Override
	public CollegeModel getModel() {
		return new CollegeModel();
	}

}
