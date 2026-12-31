package in.co.rays.proj04.ctl;

import in.co.rays.proj04.bean.FacultyBean;
import in.co.rays.proj04.model.FacultyModel;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/FacultyListCtl")
public class FacultyListCtl extends BaseListCtl<FacultyBean, FacultyModel> {

	@Override
	public String getView() {
		return ORSView.FACULTY_LIST_VIEW;
	}

	@Override
	public FacultyModel getModel() {
		return new FacultyModel();
	}
	

}
