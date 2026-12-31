package in.co.rays.proj04.ctl;

import in.co.rays.proj04.bean.SubjectBean;
import in.co.rays.proj04.model.SubjectModel;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/SubjectListCtl")
public class SubjectListCtl extends BaseListCtl<SubjectBean, SubjectModel> {

	@Override
	public String getView() {
		return ORSView.SUBJECT_LIST_VIEW;
	}

	@Override
	public SubjectModel getModel() {
		return new SubjectModel();
	}

}
