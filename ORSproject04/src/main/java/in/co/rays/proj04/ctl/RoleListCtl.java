package in.co.rays.proj04.ctl;

import in.co.rays.proj04.bean.RoleBean;
import in.co.rays.proj04.model.RoleModel;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/RoleListCtl")
public class RoleListCtl extends BaseListCtl<RoleBean, RoleModel> {

	@Override
	public String getView() {
		return ORSView.ROLE_LIST_VIEW;
	}

	@Override
	public RoleModel getModel() {
		return new RoleModel();
	}

}
