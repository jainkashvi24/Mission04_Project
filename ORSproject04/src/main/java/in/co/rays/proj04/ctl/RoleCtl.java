package in.co.rays.proj04.ctl;

import in.co.rays.proj04.bean.RoleBean;
import in.co.rays.proj04.model.RoleModel;
import in.co.rays.proj04.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/RoleCtl")
public class RoleCtl extends BaseCtl<RoleBean, RoleModel> {

	@Override
	public boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("name"))) {
			request.setAttribute("name", "Role Name is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("name"))) {
			request.setAttribute("name", "Role Name contains Alphabetes only");
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("description"))) {
			request.setAttribute("description", "Role Description is required");
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("description"))) {
			request.setAttribute("description", "Role Description contains Alphabetes only");
			pass = false;
		}

		return pass;

	}

	@Override
	public RoleBean populate(HttpServletRequest request) {

		RoleBean bean = new RoleBean();

		bean.setName(request.getParameter("name"));
		bean.setDescription(request.getParameter("description"));

		return bean;
	}

	@Override
	public String getView() {
		return ORSView.ROLE_VIEW;
	}

	@Override
	public RoleModel getModel() {
		return new RoleModel();
	}

}
