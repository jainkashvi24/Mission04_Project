package in.co.rays.proj04.ctl;

import in.co.rays.proj04.bean.CourseBean;
import in.co.rays.proj04.model.CourseModel;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/CourseListCtl")
public class CourseListCtl extends BaseListCtl<CourseBean, CourseModel> {

	@Override
	public String getView() {
		return ORSView.COURSE_LIST_VIEW;
	}

	@Override
	public CourseModel getModel() {
		return new CourseModel();
	}

}
