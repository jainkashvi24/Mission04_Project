package in.co.rays.proj04.ctl;

import in.co.rays.proj04.bean.CollegeBean;
import in.co.rays.proj04.model.CollegeModel;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/CollegeListCtl")
public class CollegeListCtl extends BaseListCtl<CollegeBean, CollegeModel> {

	@Override
	public String getView() {

		return ORSView.COLLEGE_LIST_VIEW;
	}

	@Override
	public CollegeModel getModel() {

		return new CollegeModel();
	}

}
