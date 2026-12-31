package in.co.rays.proj04.ctl;

import in.co.rays.proj04.bean.MarksheetBean;
import in.co.rays.proj04.model.MarksheetModel;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/MarksheetListCtl")
public class MarksheetListCtl extends BaseListCtl<MarksheetBean, MarksheetModel> {

	@Override
	public String getView() {
		return ORSView.MARKSHEET_LIST_VIEW;
	}

	@Override
	public MarksheetModel getModel() {
		return new MarksheetModel();
	}

}
