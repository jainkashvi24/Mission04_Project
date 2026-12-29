package in.co.rays.proj04.ctl;

import in.co.rays.proj04.bean.UserBean;
import in.co.rays.proj04.model.UserModel;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/UserListCtl")
public class UserListCtl extends BaseListCtl<UserBean, UserModel> {

	@Override
	public String getView() {
		return ORSView.USER_LIST_VIEW;
	}

	@Override
	public UserModel getModel() {
		return new UserModel();
	}

}
